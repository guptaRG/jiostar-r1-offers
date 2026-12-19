package service;

import entity.OfferEntity;
import model.request.CreateOfferRequest;

public interface OfferService {
    OfferEntity createOffer(CreateOfferRequest createOfferRequest);
}
