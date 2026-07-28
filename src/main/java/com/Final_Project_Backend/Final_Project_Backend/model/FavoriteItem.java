package com.Final_Project_Backend.Final_Project_Backend.model;

public class FavoriteItem {
    String userName;
    Long itemId;

    public FavoriteItem() {
    }

    public FavoriteItem(String userName, Long itemId) {
        this.userName = userName;
        this.itemId = itemId;
    }


    public String getUserName() {
        return userName;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }
}
