package com.Final_Project_Backend.Final_Project_Backend.repository;

import com.Final_Project_Backend.Final_Project_Backend.model.Item;
import com.Final_Project_Backend.Final_Project_Backend.model.OrderItemResponseDTO;
import java.util.List;

public interface ItemRepository {
    void createNewItem(Item item);
    Item getItemById(Long id);
    Item updateItem(OrderItemResponseDTO item);
    List<Item> getAllItems();
    Item getItemByName(String itemName);
    List<Item> searchItemsByName(String name);

}
