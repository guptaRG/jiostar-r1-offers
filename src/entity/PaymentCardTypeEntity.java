package entity;

import model.enums.CardTechnology;

import java.util.Map;

public class PaymentCardTypeEntity extends BaseEntity {
    private final CardTechnology technology;
    private final String name;
    private final Map<String, Object> meta;

    public PaymentCardTypeEntity(CardTechnology technology, String name, Map<String, Object> meta) {
        super();
        this.technology = technology;
        this.name = name;
        this.meta = meta;
    }

    public CardTechnology getTechnology() {
        return technology;
    }

    public String getName() {
        return name;
    }

    public Map<String, Object> getMeta() {
        return meta;
    }
}
