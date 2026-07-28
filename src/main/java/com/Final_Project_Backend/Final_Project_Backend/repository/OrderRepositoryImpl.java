package com.Final_Project_Backend.Final_Project_Backend.repository;

import com.Final_Project_Backend.Final_Project_Backend.enums.OrderStatus;
import com.Final_Project_Backend.Final_Project_Backend.model.Order;
import com.Final_Project_Backend.Final_Project_Backend.model.OrderItemResponseDTO;
import com.Final_Project_Backend.Final_Project_Backend.repository.mapper.OrderMapper;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepositoryImpl implements OrderRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private static final String ORDER_TABLE_NAME = "orders";

	@Autowired
	private OrderItemRepository orderItemRepository;

	@Override
	public Long createNewOrder(Order order) {
		String sql =
			"INSERT INTO " +
			ORDER_TABLE_NAME +
			" (user_name, order_date, shipping_address, total_price, order_status)" +
			" VALUES(?,?,?,?,?)";

		KeyHolder keyHolder = new GeneratedKeyHolder();

		LocalDate orderDate = order.getDate();

		if (orderDate == null) {
			orderDate = LocalDate.now();
		}

		final LocalDate finalOrderDate = orderDate;

		jdbcTemplate.update(
			connection -> {
				PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

				ps.setString(1, order.getUserName());
				ps.setDate(2, Date.valueOf(finalOrderDate)); // <-- תיקון כאן
				ps.setString(3, order.getShippingAddress());
				ps.setDouble(4, order.getTotalPrice() != null ? order.getTotalPrice() : 0.0);
				ps.setString(5, order.getOrderStatus().name());

				return ps;
			},
			keyHolder
		);

		return keyHolder.getKey().longValue();
	}

	@Override
	public Order getPendingOrderByUserName(String userName) {
			List<Order> orders = jdbcTemplate.query(
				"SELECT * FROM " + ORDER_TABLE_NAME + " WHERE user_name =? AND order_status= 'PENDING' ",
				new OrderMapper(),
				userName
			);

			if(orders.isEmpty()){
				return null;
			}

			Order order = orders.get(0);
			List<OrderItemResponseDTO> items = orderItemRepository.getItemsByOrderId(order.getId());
			order.setItemsList(items);

			return order;
	}

	@Override
	public Order updateOrderStatus(Long orderId, OrderStatus status) {
		String sql = "UPDATE " + ORDER_TABLE_NAME + " SET order_status =? WHERE order_id =? ";

		jdbcTemplate.update(sql, status.name(), orderId);

		return getOrderById(orderId);
	}


	@Override
	public Order getOrderById(Long id) {
		String sql = "SELECT * FROM " + ORDER_TABLE_NAME + " WHERE order_id =?";
		return jdbcTemplate.queryForObject(sql, new OrderMapper(), id);
	}

	@Override
	public List<Order> getAllOrderByUserName(String userName) {

			List<Order> orders = jdbcTemplate.query(
				"SELECT * FROM " + ORDER_TABLE_NAME + " WHERE user_name =? ",
				new OrderMapper(),
				userName
			);

			for (Order order : orders) {
				List<OrderItemResponseDTO> items = orderItemRepository.getItemsByOrderId(order.getId());
				order.setItemsList(items);
			}

			return orders;

	}

	@Override
	public void deleteAllOrderByUserName(String name) {
		String sql = "DELETE FROM " + ORDER_TABLE_NAME + " WHERE user_name =? ";
		jdbcTemplate.update(sql, name);
	}

	@Override
	public void deleteOrder(Long orderId) {
		String sql = "DELETE FROM " + ORDER_TABLE_NAME + " WHERE order_id =? ";

		jdbcTemplate.update(
				sql,
				orderId
		);
	}

}
