package com.ordermanagement.services.implementations;

import java.util.List;
import java.util.Optional;

import com.ordermanagement.dtos.ItemDto;
import com.ordermanagement.exceptions.CategoryNotFoundException;
import com.ordermanagement.models.Item;
import com.ordermanagement.repositories.CategoryRepository;
import com.ordermanagement.repositories.ItemRepository;
import com.ordermanagement.models.Category;
import com.ordermanagement.services.CategoryService;
import com.ordermanagement.services.ItemService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private CategoryService categoryService;

    @Override
    public Item createItem(ItemDto itemDto) throws CategoryNotFoundException {
        Category category = categoryRepository.findById(itemDto.getCategoryDto().getCategoryId())
        .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + itemDto.getCategoryDto().getCategoryId()));
        Item itemToSave = Item.builder().populateAllFields(itemDto).setCategory(category).build();
        return itemRepository.save(itemToSave);
    }

    @Override
    public Item getById(Long itemId) {
        Optional<Item> optionalItem = itemRepository.findById(itemId);
        return optionalItem.orElseThrow(null);
    }

    @Override
    public List<Item> getByName(String name) {
        List<Item> items = itemRepository.findByName(name);
        return items;
    }

    @Override
    public Item updateNameById(Long itemId, String name) {
        Item fetchedItem = getById(itemId);
        Item itemToSave = Item.builder().rePopulateAllFields(fetchedItem).setName(name).build();
        return itemRepository.save(itemToSave);
    }

    @Override
    public Item updatePriceById(Long itemId, Double price) {
        Item fetchedItem = getById(itemId);
        Item itemToSave = Item.builder().rePopulateAllFields(fetchedItem).setPrice(price).build();
        return itemRepository.save(itemToSave);
    }

    @Override
    public Item updateCategoryById(Long itemId, Long categoryId) {
        Item fetchedItem = getById(itemId);
        Category category = categoryService.getCategoryById(categoryId);
        Item itemToSave = Item.builder().rePopulateAllFields(fetchedItem).setCategory(category).build();
        return itemRepository.save(itemToSave);
    }

    @Override
    public Item updateQuantityById(Long itemId, Integer quantity) {
        Item fetchedItem = getById(itemId);
        Item itemToSave = Item.builder().rePopulateAllFields(fetchedItem).setQuantity(quantity).build();
        return itemRepository.save(itemToSave);
    }
    
}
