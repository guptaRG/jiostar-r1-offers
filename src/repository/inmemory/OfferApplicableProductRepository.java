package repository.inmemory;

import entity.OfferApplicableProductEntity;
import entity.PaymentCardTypeEntity;
import exception.DuplicateEntriesException;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class OfferApplicableProductRepository extends AbstractInMemoryRepository<OfferApplicableProductEntity> {

    private final Map<String, Map<String, String>> applicableByOfferProductId;

    public OfferApplicableProductRepository() {
        super();
        applicableByOfferProductId = new HashMap<>();
    }

    @Override
    public OfferApplicableProductEntity save(OfferApplicableProductEntity offerApplicableProductEntity) {
        if (applicableByOfferProductId.containsKey(offerApplicableProductEntity.getOffer().getId()) &&
                applicableByOfferProductId.get(offerApplicableProductEntity.getOffer().getId())
                        .containsKey(offerApplicableProductEntity.getProductId())) {
            throw new DuplicateEntriesException(PaymentCardTypeEntity.class, null);
        }
        offerApplicableProductEntity = super.save(offerApplicableProductEntity);
        applicableByOfferProductId.putIfAbsent(offerApplicableProductEntity.getOffer().getId(), new HashMap<>());
        applicableByOfferProductId.get(offerApplicableProductEntity.getOffer().getId())
                .put(offerApplicableProductEntity.getProductId(), offerApplicableProductEntity.getId());
        return offerApplicableProductEntity;
    }

    public Optional<OfferApplicableProductEntity> getByOfferIdProductId(String offerId, String productId) {
        return getById(applicableByOfferProductId.getOrDefault(offerId, new HashMap<>()).get(productId));
    }
}
