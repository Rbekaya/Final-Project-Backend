package com.Final_Project_Backend.Final_Project_Backend.repository;

import com.Final_Project_Backend.Final_Project_Backend.model.Item;
import com.Final_Project_Backend.Final_Project_Backend.model.OrderItemResponseDTO;
import com.Final_Project_Backend.Final_Project_Backend.repository.mapper.ItemMapper;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ItemRepositoryImpl implements ItemRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private static final String ITEM_TABLE_NAME = "item";

	@Override
	public void createNewItem(Item item) {
		String sql =
			"INSERT INTO " + ITEM_TABLE_NAME + " (item_name,photo_path,price,stock_available)" + " VALUES(?,?,?,?)";

		jdbcTemplate.update(
			sql,
			item.getItemName().toLowerCase(),
			item.getPhotoPath(),
			item.getPrice(),
			item.getStockAvailable()
		);
	}

	@Override
	public Item getItemById(Long id) {
		String sql = "SELECT * FROM " + ITEM_TABLE_NAME + " WHERE item_id =? ";
		return jdbcTemplate.queryForObject(sql, new ItemMapper(), id);
	}

	@Override
	public Item updateItem(OrderItemResponseDTO item) {
		String sql = "UPDATE " + ITEM_TABLE_NAME + " SET stock_available = stock_available - ? " + " WHERE item_id =? ";
		jdbcTemplate.update(sql, item.getQuantity(), item.getItemId());
		return getItemByName(item.getItemName());
	}

	@Override
	public List<Item> getAllItems() {
		String sql = "Select * FROM " + ITEM_TABLE_NAME;
		return jdbcTemplate.query(sql, new ItemMapper());
	}

	@Override
	public Item getItemByName(String itemName) {
		String sql = "SELECT * FROM " + ITEM_TABLE_NAME + " WHERE item_name = ?";
		return jdbcTemplate.queryForObject(sql, new ItemMapper(), itemName);

	}

	@Override
	public List<Item> searchItemsByName(String name) {
		String sql = "SELECT * FROM " + ITEM_TABLE_NAME + " WHERE item_name LIKE ?";
		return jdbcTemplate.query(sql, new ItemMapper(), "%" + name.toLowerCase() + "%");
	}
}
