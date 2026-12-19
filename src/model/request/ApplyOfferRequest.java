package model.request;

import model.CartBo;

public record ApplyOfferRequest(String offerCode, CartBo cart, String userId) {
}
