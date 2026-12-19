package service;

import model.CartBo;
import model.CartItem;

import java.util.ArrayList;
import java.util.List;

public class FlatDiscountApplicationService extends OfferTypeApplicationService {
    private static final int DEFAULT_FLAT_DISCOUNT_PAISA = 1000;

    @Override
    protected int calculateDiscountPaise(String offer, CartBo cart, int totalPricePaise) {
        return Math.min(DEFAULT_FLAT_DISCOUNT_PAISA, totalPricePaise);
    }

    @Override
    protected List<CartItem> distributeDiscountAcrossItems(List<CartItem> items, int totalPricePaise, int totalDiscountPaise) {
        if (items == null || items.isEmpty() || totalDiscountPaise <= 0) {
            return items;
        }

        List<CartItem> updatedItems = new ArrayList<>();
        int remainingDiscountPaise = totalDiscountPaise;

        for (int i = 0; i < items.size(); i++) {
            CartItem item = items.get(i);
            int itemSharePaise;

            if (i == items.size() - 1) {
                itemSharePaise = remainingDiscountPaise;
            } else {
                itemSharePaise = Math.round((float) item.totalPricePaise() / totalPricePaise * totalDiscountPaise);
                if (itemSharePaise > remainingDiscountPaise) {
                    itemSharePaise = remainingDiscountPaise;
                }
            }

            remainingDiscountPaise -= itemSharePaise;
            int discountedItemPricePaise = Math.max(item.totalPricePaise() - itemSharePaise, 0);

            updatedItems.add(new CartItem(
                    item.productId(),
                    item.quantity(),
                    item.totalPricePaise(),
                    item.unitPricePaise(),
                    item.variantId(),
                    discountedItemPricePaise,
                    itemSharePaise
            ));
        }

        return updatedItems;
    }
}
