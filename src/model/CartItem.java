package model;

public record CartItem(String productId, int quantity, int totalPricePaise, int unitPricePaise, String variantId,
                       int discountedPricePaise, int discountPaise) {
}
