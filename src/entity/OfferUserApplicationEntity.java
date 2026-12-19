package entity;

public class OfferUserApplicationEntity extends BaseEntity {
    private final OfferEntity offer;
    private final String userId;

    public OfferUserApplicationEntity(OfferEntity offer, String userId) {
        super();
        this.offer = offer;
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public OfferEntity getOffer() {
        return offer;
    }
}
