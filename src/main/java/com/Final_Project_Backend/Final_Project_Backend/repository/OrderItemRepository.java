package com.Final_Project_Backend.Final_Project_Backend.repository;

import com.Final_Project_Backend.Final_Project_Backend.model.OrderItem;
import com.Final_Project_Backend.Final_Project_Backend.model.OrderItemResponseDTO;
import java.util.List;

public interface OrderItemRepository {
   void addOrderItem(OrderItem orderItem);
   void removeOrderItem(Long orderId, Long itemId);
   List<OrderItemResponseDTO> getItemsByOrderId(Long orderId);
   boolean existsOrderItem(Long orderId, Long itemId);
   boolean updateQuantity(Long orderId, Long itemId);
   boolean updateReduceQuantity(Long orderId, Long itemId);

}
