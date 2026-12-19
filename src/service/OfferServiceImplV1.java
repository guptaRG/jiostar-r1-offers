package service;

import adaptor.OfferAdaptor;
import adaptor.PaymentAdaptor;
import entity.*;
import model.enums.CardTechnology;
import model.request.CreateOfferRequest;
import model.request.EligiblePaymentRequest;
import repository.inmemory.*;

import java.util.*;

public class OfferServiceImplV1 implements OfferService {
    private final OfferRepository offerRepository;
    private final OfferApplicablePaymentMethodRepository offerApplicablePaymentMethodRepository;
    private final OfferApplicableProductRepository offerApplicableProductRepository;
    private final OfferApplicableVariantRepository offerApplicableVariantRepository;
    private final PaymentCardTypeRepository paymentCardTypeRepository;

    public OfferServiceImplV1(OfferRepository offerRepository,
                              OfferApplicablePaymentMethodRepository offerApplicablePaymentMethodRepository,
                              OfferApplicableProductRepository offerApplicableProductRepository,
                              OfferApplicableVariantRepository offerApplicableVariantRepository,
                              PaymentCardTypeRepository paymentCardTypeRepository) {
        this.offerRepository = offerRepository;
        this.offerApplicablePaymentMethodRepository = offerApplicablePaymentMethodRepository;
        this.offerApplicableProductRepository = offerApplicableProductRepository;
        this.offerApplicableVariantRepository = offerApplicableVariantRepository;
        this.paymentCardTypeRepository = paymentCardTypeRepository;
    }

    @Override
    public OfferEntity createOffer(CreateOfferRequest createOfferRequest) {
        OfferEntity offer = offerRepository.save(OfferAdaptor.createRequestToEntity(createOfferRequest));
        createEligibilityDependencies(offer, createOfferRequest);
        return offer;
    }

    private void createEligibilityDependencies(final OfferEntity offer, final CreateOfferRequest createOfferRequest) {
        if (Objects.nonNull(createOfferRequest.eligibleProducts())) {
            List<OfferApplicableProductEntity> eligibleProducts = createOfferRequest.eligibleProducts()
                    .stream()
                    .map(eligibleProduct -> new OfferApplicableProductEntity(offer, eligibleProduct))
                    .toList();
            offerApplicableProductRepository.saveAll(eligibleProducts);
        }
        if (Objects.nonNull(createOfferRequest.eligibleVariants())) {
            List<OfferApplicableVariantEntity> eligibleVariants = createOfferRequest.eligibleVariants()
                    .stream()
                    .map(eligibleVariant -> new OfferApplicableVariantEntity(offer, eligibleVariant))
                    .toList();
            offerApplicableVariantRepository.saveAll(eligibleVariants);
        }
        if (Objects.nonNull(createOfferRequest.eligiblePayments())) {
            createEligiblePaymentMethods(offer, createOfferRequest.eligiblePayments());
        }
    }

    private void createEligiblePaymentMethods(OfferEntity offer, List<EligiblePaymentRequest> eligiblePayments) {
        Map<CardTechnology, Map<String, PaymentCardTypeEntity>> paymentCardTypes = new HashMap<>();
        List<PaymentCardTypeEntity> nonExistingPaymentCardTypes = new ArrayList<>();
        for (EligiblePaymentRequest eligiblePayment : eligiblePayments) {
            paymentCardTypeRepository.getByTechnologyName(eligiblePayment.paymentCardType().cardTechnology(),
                            eligiblePayment.paymentCardType().name())
                    .ifPresentOrElse(existing -> {
                        paymentCardTypes.putIfAbsent(eligiblePayment.paymentCardType().cardTechnology(),
                                new HashMap<>());
                        paymentCardTypes.get(eligiblePayment.paymentCardType().cardTechnology())
                                .put(eligiblePayment.paymentCardType().name(), existing);
                        }, () -> nonExistingPaymentCardTypes
                            .add(PaymentAdaptor.cardTypeBoToEntity(eligiblePayment.paymentCardType()))
                    );
        }
        paymentCardTypeRepository.saveAll(nonExistingPaymentCardTypes).forEach(saved -> {
            paymentCardTypes.putIfAbsent(saved.getTechnology(), new HashMap<>());
            paymentCardTypes.get(saved.getTechnology()).put(saved.getName(), saved);
        });
        offerApplicablePaymentMethodRepository.saveAll(eligiblePayments
                .stream()
                .map(eligiblePayment -> new OfferApplicablePaymentMethodEntity(offer,
                        eligiblePayment.paymentType(),
                        paymentCardTypes
                                .get(eligiblePayment.paymentCardType().cardTechnology())
                                .get(eligiblePayment.paymentCardType().name()),
                        eligiblePayment.paymentVendor())).toList());
    }
}
