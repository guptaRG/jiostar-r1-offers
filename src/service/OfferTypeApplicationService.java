package service;

import entity.OfferEntity;
import model.CartBo;
import model.CartItem;

import java.util.List;
import java.util.Objects;

public abstract class OfferTypeApplicationService {

    public final CartBo apply(OfferEntity offer, CartBo cart) {
        if (Objects.isNull(offer) || Objects.isNull(cart)) {
            return cart;
        }

        int totalPricePaise = cart.totalPricePaise();
        int discountPaise = Math.min(apply(offer, cart),
                offer.getMaxDiscountPaise() == null ? Integer.MAX_VALUE : offer.getMaxDiscountPaise());
        int discountedPricePaise = Math.max(totalPricePaise - discountPaise, 0);
        List<CartItem> updatedItems = distributeDiscountAcrossItems(cart.cartItems(), totalPricePaise, discountPaise);
        return new CartBo(updatedItems, totalPricePaise, discountedPricePaise, discountPaise);
    }

    protected abstract int apply(OfferEntity offer, List<CartItem> cart);

    protected abstract List<CartItem> distributeDiscountAcrossItems(List<CartItem> items, int totalPricePaise, int totalDiscountPaise);
}
