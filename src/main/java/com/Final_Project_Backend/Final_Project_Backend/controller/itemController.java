package com.Final_Project_Backend.Final_Project_Backend.controller;

import com.Final_Project_Backend.Final_Project_Backend.model.Item;
import com.Final_Project_Backend.Final_Project_Backend.model.OrderItemResponseDTO;
import com.Final_Project_Backend.Final_Project_Backend.service.ItemService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/item")
public class itemController {

	@Autowired
	private ItemService itemService;

	@PostMapping("/create")
	public ResponseEntity<String> createNewItem(@RequestBody Item item) {
		itemService.createNewItem(item);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body("Item created!");
	}

	@GetMapping("/{id}")
	public ResponseEntity<Item> getItemById(@PathVariable Long id) {
		Item item =  itemService.getItemById(id);

		if(item == null){
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(item);
	}

	@PutMapping("/update")
	public ResponseEntity<Item> updateItem(@RequestBody OrderItemResponseDTO item) {
		Item updatedItem = itemService.updateItem(item);

		if(updatedItem == null){
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(updatedItem);
	}

	@GetMapping("/all")
	public ResponseEntity<List<Item>> getAllItems() {
		List<Item> items =  itemService.getAllItems();
		return ResponseEntity.ok(items);
	}

	@GetMapping("/name/{name}")
	public ResponseEntity<Item> getItemByName(@PathVariable String itemName) {
		Item item =  itemService.getItemByName(itemName);

		if(item == null){
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(item);
	}

	@GetMapping("/public/search")
	public ResponseEntity<List<Item>> searchItemsByName(@RequestParam String name) {
		List<Item> items =  itemService.searchItemsByName(name);
		return ResponseEntity.ok(items);
	}
}
