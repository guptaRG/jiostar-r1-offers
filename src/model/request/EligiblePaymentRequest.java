package model.request;

import model.PaymentCardTypeBo;
import model.enums.PaymentType;
import model.enums.PaymentVendor;

public record EligiblePaymentRequest(PaymentType paymentType, PaymentCardTypeBo paymentCardType,
                                     PaymentVendor paymentVendor) {}
