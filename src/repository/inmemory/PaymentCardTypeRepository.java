package repository.inmemory;

import entity.PaymentCardTypeEntity;
import exception.DuplicateEntriesException;
import model.enums.CardTechnology;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PaymentCardTypeRepository extends AbstractInMemoryRepository<PaymentCardTypeEntity> {
    private final Map<CardTechnology, Map<String, String>> paymentCardByTechnologyName;

    public PaymentCardTypeRepository() {
        super();
        this.paymentCardByTechnologyName = new HashMap<>();
    }

    @Override
    public PaymentCardTypeEntity save(PaymentCardTypeEntity paymentCard) {
        if (paymentCardByTechnologyName.containsKey(paymentCard.getTechnology()) &&
                paymentCardByTechnologyName.get(paymentCard.getTechnology()).containsKey(paymentCard.getName())) {
            throw new DuplicateEntriesException(PaymentCardTypeEntity.class, null);
        }
        paymentCard = super.save(paymentCard);
        paymentCardByTechnologyName.putIfAbsent(paymentCard.getTechnology(), new HashMap<>());
        paymentCardByTechnologyName.get(paymentCard.getTechnology()).put(paymentCard.getName(), paymentCard.getId());
        return paymentCard;
    }

    public Optional<PaymentCardTypeEntity> getByTechnologyName(CardTechnology tech, String name) {
        return getById(paymentCardByTechnologyName.getOrDefault(tech, new HashMap<>()).get(name));
    }
}
