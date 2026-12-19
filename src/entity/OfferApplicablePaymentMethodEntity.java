package entity;

import model.enums.PaymentType;
import model.enums.PaymentVendor;

public class OfferApplicablePaymentMethodEntity extends BaseEntity {
    private final OfferEntity offer;
    private final PaymentType paymentType;
    private final PaymentCardTypeEntity paymentCardType;
    private final PaymentVendor paymentVendor;

    public OfferApplicablePaymentMethodEntity(OfferEntity offer, PaymentType paymentType,
                                              PaymentCardTypeEntity paymentCardType, PaymentVendor paymentVendor) {
        super();
        this.offer = offer;
        this.paymentType = paymentType;
        this.paymentCardType = paymentCardType;
        this.paymentVendor = paymentVendor;
    }

    public OfferEntity getOffer() {
        return offer;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public PaymentCardTypeEntity getPaymentCardType() {
        return paymentCardType;
    }

    public PaymentVendor getPaymentVendor() {
        return paymentVendor;
    }
}
