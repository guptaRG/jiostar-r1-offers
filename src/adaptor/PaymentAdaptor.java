package adaptor;

import entity.PaymentCardTypeEntity;
import model.PaymentCardTypeBo;

public final class PaymentAdaptor {

    public static PaymentCardTypeEntity cardTypeBoToEntity(PaymentCardTypeBo cardTypeBo) {
        return new PaymentCardTypeEntity(cardTypeBo.cardTechnology(), cardTypeBo.name(), cardTypeBo.meta());
    }
}
