package com.Final_Project_Backend.Final_Project_Backend.repository;

import com.Final_Project_Backend.Final_Project_Backend.model.FavoriteItem;
import com.Final_Project_Backend.Final_Project_Backend.model.FavoriteItemDTO;
import com.Final_Project_Backend.Final_Project_Backend.repository.mapper.FavoriteItemDtoMapper;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class FavoritesRepositoryImpl implements FavoritesRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private static final String FAVORITE_ITEM_TABLE_NAME = "favorites";

	@Override
	public void addToFavorites(Long itemId, String username) {
		String sql = "INSERT INTO " + FAVORITE_ITEM_TABLE_NAME + " (user_name,item_id)" + " VALUES(?,?)";
		jdbcTemplate.update(sql, username, itemId);
	}

	@Override
	public void removeFavoriteItem(Long itemId, String userName) {
		String sql = "DELETE FROM " + FAVORITE_ITEM_TABLE_NAME + " WHERE item_id =? And user_name =? ";
		jdbcTemplate.update(sql, itemId,userName);
	}

	@Override
	public List<FavoriteItemDTO> getAllFavoritesItems(String userName) {
		String sql =
			"SELECT f.user_name, i.item_id, i.item_name," +
			" i.photo_path, i.price, i.stock_available FROM " +
			FAVORITE_ITEM_TABLE_NAME +
			" AS f JOIN item i ON f.item_id = i.item_id" +
			" WHERE f.user_name = ? ";

		return jdbcTemplate.query(sql, new FavoriteItemDtoMapper(), userName);
	}
}
