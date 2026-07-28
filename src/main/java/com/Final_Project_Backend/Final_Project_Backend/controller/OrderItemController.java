package com.Final_Project_Backend.Final_Project_Backend.controller;

import com.Final_Project_Backend.Final_Project_Backend.model.Order;
import com.Final_Project_Backend.Final_Project_Backend.model.OrderItem;
import com.Final_Project_Backend.Final_Project_Backend.service.OrderItemService;
import com.Final_Project_Backend.Final_Project_Backend.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/cart")
public class OrderItemController {

	@Autowired
	private OrderItemService orderItemService;

	@Autowired
	private OrderService orderService;

	@PostMapping("/add")
	public ResponseEntity<Void> addOrderItem(@RequestBody OrderItem orderItem) {
		orderItemService.addOrderItem(orderItem);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

	@DeleteMapping("/remove/{orderId}/{itemId}")
	public ResponseEntity<Void> removeOrderItem(@PathVariable Long orderId, @PathVariable Long itemId) {
		orderItemService.removeOrderItem(orderId, itemId);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/increaseQuantity/{orderId}")
	public ResponseEntity<?> updateQuantity(@PathVariable Long orderId, @RequestParam Long itemId) {
		boolean updated = orderItemService.updateQuantity(orderId, itemId);
		if (!updated) {
			return ResponseEntity.badRequest().body("This item are no longer available");
		}

		Order updatedOrder = orderService.getOrderById(orderId);
		return ResponseEntity.ok(updatedOrder);
	}

	@PutMapping("/reduceQuantity/{orderId}")
	public ResponseEntity<?> updateReduceQuantity(@PathVariable Long orderId, @RequestParam Long itemId) {
		boolean updated = orderItemService.updateReduceQuantity(orderId,itemId);
		if(!updated){
			return ResponseEntity.badRequest().body("Only one item left in the cart, to remove click on remove button");
		}

		Order updatedOrder = orderService.getOrderById(orderId);
		return ResponseEntity.ok(updatedOrder);
	}
}
