package com.Final_Project_Backend.Final_Project_Backend.controller;

import com.Final_Project_Backend.Final_Project_Backend.model.Order;
import com.Final_Project_Backend.Final_Project_Backend.service.OrderItemService;
import com.Final_Project_Backend.Final_Project_Backend.service.OrderService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order/private")
public class OrderController {

	@Autowired
	private OrderService orderService;

	@Autowired
	private OrderItemService orderItemService;

	@PostMapping("/create")
	public ResponseEntity<Long> createNewOrder(@RequestBody Order order) {
		Long orderId =  orderService.createNewOrder(order);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(orderId);
	}

	@GetMapping("/pending")
	public ResponseEntity<Order> getPendingOrder(@RequestParam String userName) {
		Order order =  orderService.getPendingOrderByUserName(userName);
		if(order == null){
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(order);

	}

	@PutMapping("/closeOrder")
	public ResponseEntity<Order> closeOrder(@RequestParam String userName){
		Order order =  orderService.closeOrder(userName);
		if(order == null){
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(order);
	}

	@GetMapping("/allOrders")
	public ResponseEntity<List<Order>> getAllOrderByUserName(@RequestParam String userName) {
		List<Order> orders = orderService.getAllOrderByUserName(userName);
		return ResponseEntity.ok(orders);
	}

	@DeleteMapping("/delete/all/user/{userName}")
	public ResponseEntity<Void> deleteAllOrderByUserName(@PathVariable String userName) {
		orderService.deleteAllOrderByUserName(userName);
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping("/delete/{orderId}")
	public ResponseEntity<Void> deleteOrder(@PathVariable Long orderId){
		orderService.deleteOrder(orderId);
		return ResponseEntity.noContent().build();
	}
}
