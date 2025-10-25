package com.userdto;

public class Cartdto extends Productdto {
private int quantity;

public int getQuantity() {
	return quantity;
}

public void setQuantity(int quantity) {
	this.quantity = quantity;
}

public Cartdto(int id, String name, String category, double price, String productimg, int quantity) {
	super(id, name, category, price, productimg);
	this.quantity = quantity;
}

public Cartdto(int id, String name, String category, double price, String productimg) {
	super(id, name, category, price, productimg);
}
public Cartdto() {
	
}
}
