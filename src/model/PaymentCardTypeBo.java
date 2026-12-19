package model;

import model.enums.CardTechnology;

import java.util.Map;

public record PaymentCardTypeBo(String name, CardTechnology cardTechnology, Map<String, Object> meta) {}
