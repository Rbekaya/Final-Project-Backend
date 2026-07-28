package com.Final_Project_Backend.Final_Project_Backend.controller;
import com.Final_Project_Backend.Final_Project_Backend.model.FavoriteItem;
import com.Final_Project_Backend.Final_Project_Backend.model.FavoriteItemDTO;
import com.Final_Project_Backend.Final_Project_Backend.service.FavoritesService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/favorite")
public class FavoritesController {

	@Autowired
	private FavoritesService favoritesService;

	@PostMapping("/add")
	public ResponseEntity<String> addToFavorites(@RequestBody FavoriteItem favoriteItem,
											@AuthenticationPrincipal UserDetails userDetails) {

		favoritesService.addToFavorites(favoriteItem.getItemId(),userDetails.getUsername());
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body("Item added to favorites");
	}

	@DeleteMapping("/remove")
	public ResponseEntity<String> removeFavoriteItem(@RequestBody FavoriteItem favoriteItem,
													 @AuthenticationPrincipal UserDetails userDetails){
		if(favoriteItem.getItemId() == null){
			return ResponseEntity.badRequest().body("No itemId " + favoriteItem.getItemId());
		}

		favoritesService.removeFavoriteItem(favoriteItem.getItemId() , userDetails.getUsername());
		return ResponseEntity.ok("Item removed from favorites!");
	}

	@GetMapping("/all")
	public ResponseEntity<List<FavoriteItemDTO>> getAllFavoritesItems(@AuthenticationPrincipal UserDetails userDetails) {

		List<FavoriteItemDTO>  favorites = favoritesService.getAllFavoritesItems(userDetails.getUsername());
		return ResponseEntity.ok(favorites);
	}
}
