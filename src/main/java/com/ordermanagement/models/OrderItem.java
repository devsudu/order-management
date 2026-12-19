package com.ordermanagement.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Getter
@Setter
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderItemId;
    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;
    @ManyToOne
    @JoinColumn(name = "order_id")
    @JsonIgnore
    private Order order;
    // purchased item count (how may of perticular item)
    @NonNull
    private Integer quantity;
    @CreatedDate
    private Date createdAt;
    @LastModifiedDate
    private Date updatedAt;

    private OrderItem(OrderItemBuilder orderItemBuilder){
        this.order = orderItemBuilder.getOrder();
        this.item = orderItemBuilder.getItem();
        this.quantity = orderItemBuilder.getQuantity();
    }

    public static OrderItemBuilder builder(){
        return new OrderItemBuilder();
    }

    @Getter
    public static class OrderItemBuilder{
        private Item item;
        private Order order;
        private Integer quantity;

        public OrderItemBuilder setItem(Item item) {
            this.item = item;
            return this;
        }
        public OrderItemBuilder setOrder(Order order) {
            this.order = order;
            return this;
        }
        public OrderItemBuilder setQuantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }
        
        public OrderItem build(){
            return new OrderItem(this);
        }
    }
}
