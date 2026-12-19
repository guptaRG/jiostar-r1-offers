package model.response;

import entity.OfferEntity;
import model.CartBo;

public record ApplyOfferResponse(CartBo cart, OfferEntity appliedOffer) {
}
