package com.Final_Project_Backend.Final_Project_Backend.model;

import com.Final_Project_Backend.Final_Project_Backend.enums.OrderStatus;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public class Order {
    Long id;
    String userName;
    List<OrderItemResponseDTO> itemsList;
    LocalDate date = LocalDate.now();
    String shippingAddress;
    Double totalPrice;
    OrderStatus orderStatus = OrderStatus.PENDING;

    public Order() {
    }

    public Order(Long id, String userName, List<OrderItemResponseDTO> itemsList, LocalDate date, String shippingAddress, Double totalPrice, OrderStatus orderStatus) {
        this.id = id;
        this.userName = userName;
        this.itemsList = itemsList;
        this.date = date;
        this.shippingAddress = shippingAddress;
        this.totalPrice = totalPrice;
        this.orderStatus = orderStatus;
    }

    public Long getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public List<OrderItemResponseDTO> getItemsList() {
        return itemsList;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setItemsList(List<OrderItemResponseDTO> itemsList) {
        this.itemsList = itemsList;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }


}
