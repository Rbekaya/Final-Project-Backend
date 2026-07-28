package com.Final_Project_Backend.Final_Project_Backend.service;

import com.Final_Project_Backend.Final_Project_Backend.model.FavoriteItemDTO;
import com.Final_Project_Backend.Final_Project_Backend.repository.FavoritesRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
public class FavoritesServiceImpl implements FavoritesService {

	@Autowired
	private FavoritesRepository favoritesRepository;

	public void addToFavorites(Long itemId, String userName) {
		try{
			favoritesRepository.addToFavorites(itemId, userName);
		}catch(Exception e){
			throw new RuntimeException("Item already exists in your favorites", e);
		}
	}

	@Override
	public void removeFavoriteItem(Long itemId, String userName) {
		try{
			favoritesRepository.removeFavoriteItem(itemId,userName);
		}catch (DataAccessException e){
			throw new RuntimeException("Failed to remove Item" , e);
		}
	}

	@Override
	public List<FavoriteItemDTO> getAllFavoritesItems(String userName) {
		return favoritesRepository.getAllFavoritesItems(userName);
	}
}
