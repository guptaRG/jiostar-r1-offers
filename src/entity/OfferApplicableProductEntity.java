package entity;

public class OfferApplicableProductEntity extends BaseEntity {
    private final OfferEntity offer;
    private final String productId;

    public OfferApplicableProductEntity(OfferEntity offer, String productId) {
        super();
        this.offer = offer;
        this.productId = productId;
    }

    public OfferEntity getOffer() {
        return offer;
    }

    public String getProductId() {
        return productId;
    }
}
