package com.Final_Project_Backend.Final_Project_Backend.repository;

import com.Final_Project_Backend.Final_Project_Backend.model.FavoriteItem;
import com.Final_Project_Backend.Final_Project_Backend.model.FavoriteItemDTO;
import java.util.List;

public interface FavoritesRepository {
    void addToFavorites(Long itemId, String userName);
	void removeFavoriteItem(Long itemId, String userName);
	List<FavoriteItemDTO> getAllFavoritesItems(String userName);
}
