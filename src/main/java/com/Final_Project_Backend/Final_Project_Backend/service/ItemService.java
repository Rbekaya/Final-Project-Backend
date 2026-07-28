package com.Final_Project_Backend.Final_Project_Backend.service;

import com.Final_Project_Backend.Final_Project_Backend.model.Item;
import com.Final_Project_Backend.Final_Project_Backend.model.OrderItemResponseDTO;
import java.util.List;

public interface ItemService {
	void createNewItem(Item item);
	Item getItemById(Long id);
	Item updateItem(OrderItemResponseDTO item);
	boolean isOutOfStock(Long itemId);
	List<Item> getAllItems();
	Item getItemByName(String itemName);
	List<Item> searchItemsByName(String name);
}
