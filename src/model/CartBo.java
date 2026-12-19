package model;

import java.util.List;

public record CartBo(List<CartItem> cartItems, int totalPricePaise, int discountedPricePaise, int totalDiscountPaise) {
}
