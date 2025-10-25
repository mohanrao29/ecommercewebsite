package com.userdto;

public class Orderdto {
private int oid;
private int pid;
private String productname;
private String date;
private int quantity;
private int userid;
public int getUserid() {
	return userid;
}
public void setUserid(int userid) {
	this.userid = userid;
}
public Orderdto(int userid) {
	super();
	this.userid = userid;
}
public Orderdto(int oid, int pid, String productname, String date, int quantity) {
	super();
	this.oid = oid;
	this.pid = pid;
	this.productname = productname;
	this.date = date;
	this.quantity = quantity;
}
public int getOid() {
	return oid;
}
public void setOid(int oid) {
	this.oid = oid;
}
public int getPid() {
	return pid;
}
public void setPid(int pid) {
	this.pid = pid;
}
public String getProductname() {
	return productname;
}
public void setProductname(String productname) {
	this.productname = productname;
}
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public Orderdto() {
	super();
}
@Override
public String toString() {
	return "Orderdto [oid=" + oid + ", pid=" + pid + ", productname=" + productname + ", date=" + date + ", quantity="
			+ quantity + ", userid=" + userid + "]";
}

}
