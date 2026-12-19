package com.ordermanagement.models;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    @NonNull
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
    @NonNull
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<OrderItem> orderItems;
    @NonNull
    @LastModifiedDate
    private Date orderDate;
    @NonNull
    private Double totalPrice;
    @CreatedDate
    private Date createdAt;
    @LastModifiedDate
    private Date updatedAt;

    private Order(OrderBuilder orderBuilder){
        this.customer = orderBuilder.getCustomer();
        this.orderItems = orderBuilder.getOrderItems();
        this.orderDate = orderBuilder.getOrderDate();
        this.totalPrice = orderBuilder.getTotalPrice();
    }

    public static OrderBuilder builder(){
        return new OrderBuilder();
    }

    @Getter
    public static class OrderBuilder{
        private Long orderId;
        private Customer customer;
        private List<OrderItem> orderItems;
        private Date orderDate;
        private Double totalPrice;

        public OrderBuilder setOrderId(Long orderId) {
            this.orderId = orderId;
            return this;
        }
        public OrderBuilder setCustomer(Customer customer) {
            this.customer = customer;
            return this;
        }
        public OrderBuilder setOrderItems(List<OrderItem> orderItems) {
            this.orderItems = orderItems;
            return this;
        }
        public OrderBuilder setOrderDate(Date orderDate) {
            this.orderDate = orderDate;
            return this;
        }
        public OrderBuilder setTotalPrice(Double totalPrice) {
            this.totalPrice = totalPrice;
            return this;
        }

        public Order build(){
            return new Order(this);
        }
    }
}
