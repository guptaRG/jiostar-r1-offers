package entity;

import model.enums.OfferType;

import java.util.Date;

public class OfferEntity extends BaseEntity {
    private final String name;
    private final String code;
    private final OfferType type;
    private final Date startDate;
    private final Date endDate;
    private final Integer maxUsage;
    private final Integer maxUsagePerUser;
    private final Integer minCartValuePaise;
    private final Integer maxDiscountPaise;
    private final int valueBps;

    public OfferEntity(String name, String code, OfferType type, Date startDate, Date endDate, Integer maxUsage,
                       Integer maxUsagePerUser, Integer minCartValuePaise, Integer maxDiscountPaise, int valueBps) {
        super();
        this.name = name;
        this.code = code;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxUsage = maxUsage;
        this.maxUsagePerUser = maxUsagePerUser;
        this.minCartValuePaise = minCartValuePaise;
        this.maxDiscountPaise = maxDiscountPaise;
        this.valueBps = valueBps;
    }

    public int getValueBps() {
        return valueBps;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Integer getMaxDiscountPaise() {
        return maxDiscountPaise;
    }

    public OfferType getType() {
        return type;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public Integer getMaxUsage() {
        return maxUsage;
    }

    public Integer getMaxUsagePerUser() {
        return maxUsagePerUser;
    }

    public Integer getMinCartValuePaise() {
        return minCartValuePaise;
    }
}
