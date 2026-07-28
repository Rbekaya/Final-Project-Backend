package com.Final_Project_Backend.Final_Project_Backend.model;

public class Item {
    Long itemId;
    String itemName;
    String photoPath;
    double price;
    int stockAvailable;

    public Item() {
    }

    public Item(Long itemId, String itemName, String photoPath, double price, int stockAvailable) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.photoPath = photoPath;
        this.price = price;
        this.stockAvailable = stockAvailable;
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
