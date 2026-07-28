package com.Final_Project_Backend.Final_Project_Backend.service;

import com.Final_Project_Backend.Final_Project_Backend.model.Item;
import com.Final_Project_Backend.Final_Project_Backend.model.OrderItemResponseDTO;
import com.Final_Project_Backend.Final_Project_Backend.repository.ItemRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
public class ItemServiceImpl implements ItemService {

	@Autowired
	private ItemRepository itemRepository;

	@Override
	public void createNewItem(Item item) {
		String itemName = item.getItemName().toLowerCase();

		if (itemRepository.getItemByName(itemName) != null) {
			throw new RuntimeException("Item already exists");
		}

		try {
			itemRepository.createNewItem(item);
		} catch (DataAccessException e) {
			throw new RuntimeException("Failed to create item", e);
		}
	}

	@Override
	public Item getItemById(Long id) {
		return itemRepository.getItemById(id);
	}

	@Override
	public Item updateItem(OrderItemResponseDTO item) {
		try {
			return itemRepository.updateItem(item);
		} catch (DataAccessException e) {
			throw new RuntimeException("Failed to update item", e);
		}
	}

	@Override
	public boolean isOutOfStock(Long itemId) {
		Item item = itemRepository.getItemById(itemId);
		if(item == null){
			throw new RuntimeException("item not found");
		}
		return item.getStockAvailable() == 0;
	}

	@Override
	public List<Item> getAllItems() {
		return itemRepository.getAllItems();
	}

	@Override
	public Item getItemByName(String itemName) {
		if (itemName == null || itemName.isBlank()) {
			throw new IllegalArgumentException("No item name");
		}
		return itemRepository.getItemByName(itemName.toLowerCase());
	}

	@Override
	public List<Item> searchItemsByName(String name) {
		return itemRepository.searchItemsByName(name);
	}
}
