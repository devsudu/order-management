package com.ordermanagement.services;

import java.util.List;

import com.ordermanagement.dtos.ItemDto;
import com.ordermanagement.exceptions.CategoryNotFoundException;
import com.ordermanagement.models.Item;

public interface ItemService {
    Item createItem(ItemDto itemDto) throws CategoryNotFoundException;

    Item getById(Long itemId);

    List<Item> getByName(String name);

    Item updateNameById(Long itemId, String name);

    Item updatePriceById(Long itemId, Double price);

    Item updateCategoryById(Long itemId, Long categoryId);

    Item updateQuantityById(Long itemId, Integer quantity);
}