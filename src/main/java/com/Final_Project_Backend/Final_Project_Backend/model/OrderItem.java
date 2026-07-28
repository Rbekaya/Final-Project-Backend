package com.Final_Project_Backend.Final_Project_Backend.model;

public class OrderItem {

	private Long orderId;
	private Long itemId;
	private int quantity;

	public OrderItem(Long orderId, Long itemId, int quantity) {
		this.orderId = orderId;
		this.itemId = itemId;
		this.quantity = quantity;
	}

	public OrderItem() {}

	public Long getOrderId() {
		return orderId;
	}

	public Long getItemId() {
		return itemId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
}
