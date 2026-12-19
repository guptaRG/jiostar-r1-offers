package service;

import exception.InvalidRequestException;
import model.CartBo;
import model.request.ApplyOfferRequest;
import model.response.ApplyOfferResponse;
import repository.inmemory.*;
import util.StringUtil;

import java.util.Objects;
import java.util.Optional;

public class OfferApplicationServiceImplV1 implements OfferApplicationService{
    private final OfferRepository offerRepository;
    private final UserOrderRepository userOrderRepository;
    private final OfferUserApplicationRepository offerUserApplicationRepository;
    private final OfferApplicableProductRepository offerApplicableProductRepository;
    private final OfferApplicableVariantRepository offerApplicableVariantRepository;

    public OfferApplicationServiceImplV1(OfferRepository offerRepository, UserOrderRepository userOrderRepository,
                                         OfferUserApplicationRepository offerUserApplicationRepository,
                                         OfferApplicableProductRepository offerApplicableProductRepository,
                                         OfferApplicableVariantRepository offerApplicableVariantRepository) {
        this.offerRepository = offerRepository;
        this.userOrderRepository = userOrderRepository;
        this.offerUserApplicationRepository = offerUserApplicationRepository;
        this.offerApplicableProductRepository = offerApplicableProductRepository;
        this.offerApplicableVariantRepository = offerApplicableVariantRepository;
    }

    @Override
    public ApplyOfferResponse applyOffer(ApplyOfferRequest request) {
        if (Objects.isNull(request)) {
            throw new InvalidRequestException("Apply offer request cannot be null", null);
        }
        if (StringUtil.isEmpty(request.offerCode())) {
            throw new InvalidRequestException("Offer code cannot be blank", null);
        }
        if (request.cart() == null) {
            throw new InvalidRequestException("CartBo cannot be null", null);
        }

        Optional<String> offerOptional = offerRepository.getByCode(request.offerCode());
        if (offerOptional.isEmpty()) {
            throw new InvalidRequestException("Offer not found for code: " + request.offerCode(), null);
        }

        String offer = offerOptional.get();
        OfferTypeApplicationService discountService = OfferTypeServiceFactory.getService(offer);
        CartBo updatedCart = discountService.apply(offer, request.cart());

        return new ApplyOfferResponse(updatedCart, offer);
    }
}
