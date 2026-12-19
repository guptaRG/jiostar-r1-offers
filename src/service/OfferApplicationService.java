package service;

import model.request.ApplyOfferRequest;
import model.response.ApplyOfferResponse;

public interface OfferApplicationService {
    ApplyOfferResponse applyOffer(ApplyOfferRequest request);
}
