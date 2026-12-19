package com.ordermanagement.controllers;

import java.util.List;
import java.util.stream.Collectors;

import com.ordermanagement.dtos.ItemDto;
import com.ordermanagement.exceptions.CategoryNotFoundException;
import com.ordermanagement.exceptions.RequiredParamException;
import com.ordermanagement.models.Item;
import com.ordermanagement.services.ItemService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/v1/item")
public class ItemController {
    @Autowired
    private ItemService itemService;

    @PostMapping
    public ResponseEntity<ItemDto> create(@RequestBody ItemDto itemDto) throws RequiredParamException, CategoryNotFoundException{
        itemDto.validateItemDto();
        Item newItem = itemService.createItem(itemDto);
        ItemDto itemDtoRes = ItemDto.from(newItem);
        return new ResponseEntity<ItemDto>(itemDtoRes, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ItemDto> getIemById(@RequestParam("id") Long itemId){
        Item item = itemService.getById(itemId);
        ItemDto ItemDtoRes = ItemDto.from(item);
        return new ResponseEntity<ItemDto>(ItemDtoRes, HttpStatus.OK);
    }

    @GetMapping("/name")
    public ResponseEntity<List<ItemDto>> getItemByName(@RequestParam("name") String name){
        List<Item> items = itemService.getByName(name);
        List<ItemDto> itemDtoRes = items.stream().map(item -> ItemDto.from(item)).collect(Collectors.toList());
        return new ResponseEntity<List<ItemDto>>(itemDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/id/{id}/name")
    public ResponseEntity<ItemDto> updateNameById(@PathVariable("id") Long itemId, @RequestParam("name") String name){
        Item item = itemService.updateNameById(itemId, name);
        ItemDto itemDtoRes = ItemDto.from(item);
        return new ResponseEntity<ItemDto>(itemDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/id/{id}/price")
    public ResponseEntity<ItemDto> updatePriceById(@PathVariable("id") Long itemId, @RequestParam("price") Double price){
        Item item = itemService.updatePriceById(itemId, price);
        ItemDto itemDtoRes = ItemDto.from(item);
        return new ResponseEntity<ItemDto>(itemDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/id/{id}/categoryId")
    public ResponseEntity<ItemDto> updateCategoryById(@PathVariable("id") Long itemId, @RequestParam("categoryId") Long categoryId){
        Item item = itemService.updateCategoryById(itemId, categoryId);
        ItemDto itemDtoRes = ItemDto.from(item);
        return new ResponseEntity<ItemDto>(itemDtoRes, HttpStatus.OK);
    }
    
    @PatchMapping("/id/{id}/quantity")
    public ResponseEntity<ItemDto> updateQuantityById(@PathVariable("id") Long itemId, @RequestParam("quantity") Integer quantity){
        Item item = itemService.updateQuantityById(itemId, quantity);
        ItemDto itemDtoRes = ItemDto.from(item);
        return new ResponseEntity<ItemDto>(itemDtoRes, HttpStatus.OK);
    }
}
