package com.Final_Project_Backend.Final_Project_Backend.model;

public class OrderItemResponseDTO {

    private Long itemId;
    private String itemName;
    private String photoPath;
    private double price;
    private int stockAvailable;
    private int quantity;

    public OrderItemResponseDTO() {
    }

    public OrderItemResponseDTO(Long itemId, String itemName, String photoPath, double price, int stockAvailable, int quantity) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.photoPath = photoPath;
        this.price = price;
        this.stockAvailable = stockAvailable;
        this.quantity = quantity;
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

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "OrderItemResponseDTO{" +
                "itemId=" + itemId +
                ", itemName='" + itemName + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", stockAvailable=" + stockAvailable +
                '}';
    }
}