package service;

import exception.InvalidRequestException;
import model.enums.OfferType;

public final class OfferTypeServiceFactory {
    private OfferTypeServiceFactory() {
    }

    public static OfferTypeApplicationService getService(OfferType type) {
        if (type == OfferType.FLAT_DISCOUNT) {
            return new FlatDiscountApplicationService();
        }
        if (type == OfferType.PERCENTAGE_DISCOUNT) {
            return new PercentageDiscountApplicationService();
        }
        throw new InvalidRequestException("Unsupported offer type: " + type, null);
    }

    public static OfferTypeApplicationService getService(String offer) {
        return getService(offer.getType());
    }
}
