package entity;

public class OfferApplicableVariantEntity extends BaseEntity {
    private final OfferEntity offer;
    private final String variantId;

    public OfferApplicableVariantEntity(OfferEntity offer, String variantId) {
        super();
        this.offer = offer;
        this.variantId = variantId;
    }

    public OfferEntity getOffer() {
        return offer;
    }

    public String getVariantId() {
        return variantId;
    }
}
