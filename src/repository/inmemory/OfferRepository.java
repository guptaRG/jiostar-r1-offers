package repository.inmemory;

import entity.OfferEntity;
import exception.DuplicateEntriesException;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class OfferRepository extends AbstractInMemoryRepository<OfferEntity> {
    private final Map<String, String> offersByCode;

    public OfferRepository() {
        super();
        this.offersByCode = new HashMap<>();
    }

    @Override
    public OfferEntity save(OfferEntity offer) {
        if (offersByCode.containsKey(offer.getCode())) {
            throw new DuplicateEntriesException(OfferEntity.class, null);
        }
        offer = super.save(offer);
        offersByCode.put(offer.getCode(), offer.getId());
        return offer;
    }

    public Optional<OfferEntity> getByCode(String code) {
        return getById(offersByCode.get(code));
    }
}
