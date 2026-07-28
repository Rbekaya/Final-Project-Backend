package com.Final_Project_Backend.Final_Project_Backend.service;

import com.Final_Project_Backend.Final_Project_Backend.model.OrderItem;
import com.Final_Project_Backend.Final_Project_Backend.model.OrderItemResponseDTO;
import com.Final_Project_Backend.Final_Project_Backend.repository.OrderItemRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
public class OrderItemServiceImpl implements OrderItemService {

	@Autowired
	private OrderItemRepository orderItemRepository;

	@Autowired
	private OrderService orderService;

	@Override
	public void addOrderItem(OrderItem orderItem) {
		try {
			orderItemRepository.addOrderItem(orderItem);
		} catch (DataAccessException e) {
			throw new RuntimeException("Failed to add item to order with id: " + orderItem.getOrderId(), e);
		}
	}

	@Override
	public void removeOrderItem(Long orderId, Long itemId) {
		orderItemRepository.removeOrderItem(orderId, itemId);

		if (orderItemRepository.getItemsByOrderId(orderId).isEmpty()) {
			orderService.deleteOrder(orderId);
		}
	}

	@Override
	public List<OrderItemResponseDTO> getItemsByOrderId(Long orderId) {
		try {
			return orderItemRepository.getItemsByOrderId(orderId);
		} catch (DataAccessException e) {
			throw new RuntimeException("Failed to get order items ", e);
		}
	}

	@Override
	public boolean updateQuantity(Long orderId, Long itemId) {
		try {
			orderItemRepository.updateQuantity(orderId, itemId);
			orderService.updateOrderTotalPrice(orderId);
			return true;
		} catch (Exception e) {
			throw new RuntimeException("Failed to increase quantity", e);
		}
	}

	@Override
	public boolean updateReduceQuantity(Long orderId, Long itemId) {
		try {
			orderItemRepository.updateReduceQuantity(orderId, itemId);
			orderService.updateOrderTotalPrice(orderId);
			return true;
		} catch (Exception e) {
			throw new RuntimeException("Failed to reduce quantity", e);
		}
	}
}
