package com.ordermanagement.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.ordermanagement.exceptions.CustomerNotFoundException;
import com.ordermanagement.models.Order;

@Data
@NoArgsConstructor
public class OrderDto {
    private Long orderId;
    private CustomerDto customerDto;
    private List<OrderItemDto> orderItemDtos;
    private Date orderDate;
    private Double totalPrice;
    private Date createdAt;
    private Date updatedAt;

    private OrderDto(Order order) throws CustomerNotFoundException{
        this.orderId = order.getOrderId();
        if (order.getCustomer() != null) {
            this.customerDto = CustomerDto.from(order.getCustomer());
        }
        this.orderItemDtos = new ArrayList<>();
        order.getOrderItems().stream().forEach(orderItem -> {
            try {
                this.orderItemDtos.add(OrderItemDto.from(orderItem));
            } catch (CustomerNotFoundException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        });

        this.orderDate = order.getOrderDate();
        this.totalPrice = order.getTotalPrice();
        this.createdAt = order.getCreatedAt();
        this.updatedAt = order.getUpdatedAt();
    }

    public static OrderDto from(Order order) throws CustomerNotFoundException{
        return new OrderDto(order);
    }
}
