package com.Final_Project_Backend.Final_Project_Backend.repository;

import com.Final_Project_Backend.Final_Project_Backend.model.OrderItem;
import com.Final_Project_Backend.Final_Project_Backend.model.OrderItemResponseDTO;
import com.Final_Project_Backend.Final_Project_Backend.repository.mapper.OrderItemRequestDTOMapper;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class OrderItemRepositoryImpl implements OrderItemRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private static final String ORDERED_ITEMS_TABLE_NAME = "ordered_items";

	private static final String ORDER_TABLE_NAME = "orders";

	@Override
	public void addOrderItem(OrderItem orderItem) {
		if (existsOrderItem(orderItem.getOrderId(), orderItem.getItemId())) {
			String sql = "UPDATE " + ORDERED_ITEMS_TABLE_NAME +
						" SET quantity = quantity+1 WHERE order_id=? AND item_id = ? ";
			jdbcTemplate.update(sql, orderItem.getOrderId(), orderItem.getItemId());
		} else {
			String sql ="INSERT INTO " + ORDERED_ITEMS_TABLE_NAME + " (order_id, item_id, quantity)" + " VALUES(?, ?, ?) ";
			jdbcTemplate.update(sql, orderItem.getOrderId(), orderItem.getItemId(), orderItem.getQuantity());
		}
		updateOrderTotalPrice(orderItem.getOrderId());
	}

	private void updateOrderTotalPrice(Long orderId) {
		String sql = "UPDATE " + ORDER_TABLE_NAME +
					" SET total_price = (SELECT COALESCE(SUM(i.price * oi.quantity), 0) " +
					" FROM "+ ORDERED_ITEMS_TABLE_NAME + " oi " +
					" JOIN item i ON oi.item_id = i.item_id " +
					" WHERE oi.order_id = ? ) WHERE order_id = ?";

		jdbcTemplate.update(sql, orderId, orderId);
	}

	@Override
	public List<OrderItemResponseDTO> getItemsByOrderId(Long orderId) {
		String sql = "SELECT i.item_id, i.item_name, i.photo_path, i.price, i.stock_available, " +
					" oi.quantity" +
					" FROM " + ORDERED_ITEMS_TABLE_NAME + " oi" +
					" JOIN item i ON oi.item_id = i.item_id " +
					" WHERE oi.order_id = ?";
		return jdbcTemplate.query(sql, new OrderItemRequestDTOMapper(), orderId);
	}

	@Override
	public boolean existsOrderItem(Long orderId, Long itemId) {
		String sql = "SELECT COUNT (*) FROM " + ORDERED_ITEMS_TABLE_NAME +
					" WHERE order_id =? AND item_id =  ? ";

		Integer count = jdbcTemplate.queryForObject(sql, Integer.class, orderId, itemId);
		return count > 0;
	}

	@Override
	public boolean  updateQuantity(Long orderId, Long itemId) {
		String sql ="UPDATE " + ORDERED_ITEMS_TABLE_NAME + " oi" +
					" SET quantity = quantity+1 WHERE oi.order_id =? AND oi.item_id =? " +
					" AND oi.quantity <  (SELECT stock_available FROM item WHERE item_id = ?)";

        int rows = jdbcTemplate.update(
                sql,
                orderId,
                itemId,
                itemId
        );

        if (rows > 0){
			updateOrderTotalPrice(orderId);
			return true;
		} ;
		return false;
	}

    @Override
    public boolean updateReduceQuantity(Long orderId, Long itemId) {
        String sql = "UPDATE " + ORDERED_ITEMS_TABLE_NAME +
					" SET quantity = quantity-1 WHERE order_id =? AND item_id =? AND quantity > 1";

        int rows = jdbcTemplate.update(
                sql,
                orderId,
                itemId
        );

        if( rows > 0){
			updateOrderTotalPrice(orderId);
			return true;
		} ;
		return false;
    }

	@Override
	public void removeOrderItem(Long orderId, Long itemId) {
		String sql = "DELETE FROM " + ORDERED_ITEMS_TABLE_NAME +
					" WHERE order_id = ? AND item_id = ?";
		jdbcTemplate.update(sql, orderId, itemId);
	}

}
