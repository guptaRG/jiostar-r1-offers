package entity;

import java.util.Date;

public class UserOrderEntity extends BaseEntity {
    private final String userId;
    private final int orderValuePaise;
    private final Date orderDate;

    public UserOrderEntity(String userId, Integer orderValuePaise, Date orderDate) {
        super();
        this.userId = userId;
        this.orderValuePaise = orderValuePaise;
        this.orderDate = orderDate;
    }

    public String getUserId() {
        return userId;
    }

    public Integer getOrderValuePaise() {
        return orderValuePaise;
    }

    public Date getOrderDate() {
        return orderDate;
    }
}
