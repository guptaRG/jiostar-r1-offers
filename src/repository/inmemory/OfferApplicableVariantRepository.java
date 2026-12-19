package repository.inmemory;

import entity.OfferApplicableVariantEntity;
import entity.PaymentCardTypeEntity;
import exception.DuplicateEntriesException;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class OfferApplicableVariantRepository extends AbstractInMemoryRepository<OfferApplicableVariantEntity> {

    private final Map<String, Map<String, String>> applicableByOfferVariantId;

    public OfferApplicableVariantRepository() {
        super();
        applicableByOfferVariantId = new HashMap<>();
    }

    @Override
    public OfferApplicableVariantEntity save(OfferApplicableVariantEntity offerApplicableVariantEntity) {
        if (applicableByOfferVariantId.containsKey(offerApplicableVariantEntity.getOffer().getId()) &&
                applicableByOfferVariantId.get(offerApplicableVariantEntity.getOffer().getId())
                        .containsKey(offerApplicableVariantEntity.getVariantId())) {
            throw new DuplicateEntriesException(PaymentCardTypeEntity.class, null);
        }
        offerApplicableVariantEntity = super.save(offerApplicableVariantEntity);
        applicableByOfferVariantId.putIfAbsent(offerApplicableVariantEntity.getOffer().getId(), new HashMap<>());
        applicableByOfferVariantId.get(offerApplicableVariantEntity.getOffer().getId())
                .put(offerApplicableVariantEntity.getVariantId(), offerApplicableVariantEntity.getId());
        return offerApplicableVariantEntity;
    }

    public Optional<OfferApplicableVariantEntity> getByOfferIdVariantId(String offerId, String variantID) {
        return getById(applicableByOfferVariantId.getOrDefault(offerId, new HashMap<>()).get(variantID));
    }
}
