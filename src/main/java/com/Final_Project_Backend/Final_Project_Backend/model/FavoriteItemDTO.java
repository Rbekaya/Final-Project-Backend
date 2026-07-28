package com.Final_Project_Backend.Final_Project_Backend.model;

public class FavoriteItemDTO {

    private String userName;
    private Long itemId;
    private String itemName;
    private String photoPath;
    private double price;
    private int stockAvailable;

    public FavoriteItemDTO() {
    }

    public FavoriteItemDTO(String userName, Long itemId, String itemName, String photoPath, double price, int stockAvailable) {
        this.userName = userName;
        this.itemId = itemId;
        this.itemName = itemName;
        this.photoPath = photoPath;
        this.price = price;
        this.stockAvailable = stockAvailable;
    }

    public String getUserName() {
        return userName;
    }

    public Long getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public double getPrice() {
        return price;
    }

    public int getStockAvailable() {
        return stockAvailable;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStockAvailable(int stockAvailable) {
        this.stockAvailable = stockAvailable;
    }
}
