package com.rays.autowiring.byconstructor;

public class Inventory {

	private int stock;

	public Inventory() {

	}
	
//	public Inventory(int stock) {
//		this.stock = stock;
//	}
//	
	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public int bookSold(int book) {
		stock = stock - book;
		return stock;
	}

}