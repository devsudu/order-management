package com.ordermanagement.services.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.ordermanagement.dtos.GetOrderDto;
import com.ordermanagement.exceptions.CustomerNotFoundException;
import com.ordermanagement.exceptions.OrderNotFoundException;
import com.ordermanagement.models.Customer;
import com.ordermanagement.models.Item;
import com.ordermanagement.models.Order;
import com.ordermanagement.models.OrderItem;
import com.ordermanagement.repositories.CustomerRepository;
import com.ordermanagement.repositories.OrderRepository;
import com.ordermanagement.services.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Order createOrder(GetOrderDto getOrderDto) throws CustomerNotFoundException {
        Customer customer = customerRepository.findById(getOrderDto.getCustomerDto().getCustomerId()).orElseThrow(() -> new CustomerNotFoundException("Customer with id "+getOrderDto.getCustomerDto().getCustomerId()+" does not exists"));
        List<OrderItem> orderItems = new ArrayList<>();
        getOrderDto.getSelectedItemDtos().stream().forEach(selectedItemDto -> orderItems.add(
            OrderItem.builder()
            .setItem(Item.builder().setItemId(selectedItemDto.getItemDto().getItemId()).build())
            .setQuantity(selectedItemDto.getQuantity())
            .build()));
        
        Double totalPrice = getOrderDto.getSelectedItemDtos().stream()
            .mapToDouble(selectedItemDto -> selectedItemDto.getItemDto().getPrice() * selectedItemDto.getQuantity())
            .sum();

        Order orderToSave = Order.builder()
            .setCustomer(customer)
            .setOrderItems(orderItems)
            .setTotalPrice(totalPrice)
            .build();

        orderItems.forEach(item -> item.setOrder(orderToSave));
        
        Order savedOrder = orderRepository.save(orderToSave);
        return savedOrder;
    }

    @Override
    public Order getById(Long orderId) throws OrderNotFoundException {
        Optional<Order> fetchedOrder = orderRepository.findById(orderId);
        return fetchedOrder.orElseThrow(() -> new OrderNotFoundException("Order with id "+orderId+" not found"));
    }
    
}
