package adaptor;

import entity.OfferEntity;
import model.request.CreateOfferRequest;

public final class OfferAdaptor {

    public static OfferEntity createRequestToEntity(CreateOfferRequest createOfferRequest) {
        return new OfferEntity(createOfferRequest.name(), createOfferRequest.code(), createOfferRequest.type(),
                createOfferRequest.startDate(), createOfferRequest.endDate(), createOfferRequest.maxUsage(),
                createOfferRequest.maxUsagePerUser(), createOfferRequest.minCartValuePaise(),
                createOfferRequest.maxDiscountPaise(), createOfferRequest.valueBps());
    }
}
