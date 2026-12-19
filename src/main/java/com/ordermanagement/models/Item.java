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

import com.ordermanagement.dtos.ItemDto;
import com.fasterxml.jackson.annotation.JsonIgnore;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Data
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;
    @NonNull
    private String name;
    @NonNull
    @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "category_id", nullable = false)
    @JoinColumn(name = "category_id")
    private Category category;
    private Double price;
    @JsonIgnore
    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> oderItems;
    // available quantity
    @NonNull
    private Integer quantity;
    @CreatedDate
    private Date createdAt;
    @LastModifiedDate
    private Date updatedAt;

    private Item(ItemBuilder itemBuilder){
        this.itemId = itemBuilder.getItemId();
        this.name = itemBuilder.getName();
        this.category = itemBuilder.getCategory();
        this.price = itemBuilder.getPrice();
        this.oderItems = itemBuilder.getOderItems();
        this.quantity = itemBuilder.getQuantity();
    }

    public static ItemBuilder builder() {
        return new ItemBuilder();
    }

    @Getter
    public static class ItemBuilder{
        private Long itemId;
        private String name;
        private Category category;
        private Double price;
        private List<OrderItem> oderItems;
        private Integer quantity;
        private Date createdAt;
        private Date updatedAt;

        public ItemBuilder setItemId(Long itemId) {
            this.itemId = itemId;
            return this;
        }
        public ItemBuilder setName(String name) {
            this.name = name;
            return this;
        }
        public ItemBuilder setCategory(Category category) {
            this.category = category;
            return this;
        }
        public ItemBuilder setPrice(Double price) {
            this.price = price;
            return this;
        }
        public ItemBuilder setOderItems(List<OrderItem> oderItems) {
            this.oderItems = oderItems;
            return this;
        }
        public ItemBuilder setQuantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }
        public ItemBuilder setCreatedAt(Date createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public ItemBuilder setUpdatedAt(Date updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public ItemBuilder populateAllFields(ItemDto itemDto) {
            this.itemId = itemDto.getItemId();
            this.name = itemDto.getName();
            this.price = itemDto.getPrice();
            this.quantity = itemDto.getQuantity();
            return this;
        }

        public ItemBuilder rePopulateAllFields(Item item) {
            this.itemId = item.getItemId();
            this.name = item.getName();
            this.category = item.getCategory();
            this.price = item.getPrice();
            this.oderItems = item.getOderItems();
            this.quantity = item.getQuantity();
            return this;
        }

        public Item build(){
            return new Item(this);
        }
    }
}
