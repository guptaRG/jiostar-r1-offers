# JioStar Coding Round: Offer Application

1. Apply 1 promo code on cart and get discounted value
2. Apply based on criteria(cart val, 1st time user, once per user, etc)
3. Types of promos(flat, percentage, etc)
4. View all codes (non P0)
5. Recommend codes on cart

Offer
code, name, type(flat, percent, bogo), startDate, endDate, maxUsage, maxUsagePerUser, minCartValue, isActive, isPerUser

OfferUserApplication
offerId, userId, appliedAt, active

UserOrder
orderId, userId, orderDate

OfferApplicableProduct
offerId, productId

OfferApplicableVariant
offerId, variantId

OfferApplicablePaymentMethod
offerId, paymentType(cc, dc, upi), paymentCardTypeId, paymentVendor(paytm, phonpe, idfc, hdfc)

PaymentCardType
technology(visa, mastercard, rupay), name, meta

Flows:
1. Apply offer(offer code, cart products with value, total cart value) -> valid or not, cart products with discounted value, total value - discount
2. Order placement -> add user order, offer user application
