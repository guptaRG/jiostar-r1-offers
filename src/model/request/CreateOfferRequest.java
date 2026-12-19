package model.request;

import model.enums.OfferType;

import java.util.Date;
import java.util.List;

public record CreateOfferRequest(String name, String code, OfferType type, Date startDate, Date endDate,
                                 Integer maxUsage, Integer maxUsagePerUser, Integer minCartValuePaise,
                                 Integer maxDiscountPaise, int valueBps, List<String> eligibleProducts,
                                 List<String> eligibleVariants, List<EligiblePaymentRequest> eligiblePayments) {
}
