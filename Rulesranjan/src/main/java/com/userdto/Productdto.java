package com.userdto;

public class Productdto {
private int id;
private String name;
private String category;
private double price;
private String productimg;
public Productdto(int id, String name, String category, double price, String productimg) {
	super();
	this.id = id;
	this.name = name;
	this.category = category;
	this.price = price;
	this.productimg = productimg;
}
public Productdto(String name, String category, double price, String productimg) {
	super();
	this.name = name;
	this.category = category;
	this.price = price;
	this.productimg = productimg;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public String getProductimg() {
	return productimg;
}
public void setProductimg(String productimg) {
	this.productimg = productimg;
}
public Productdto() {
	super();
}
@Override
public String toString() {
	return "Productdto [id=" + id + ", name=" + name + ", category=" + category + ", price=" + price + ", productimg="
			+ productimg + "]";
}

}
