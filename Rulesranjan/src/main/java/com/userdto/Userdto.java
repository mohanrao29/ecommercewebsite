package com.userdto;

public class Userdto {
private int id;
private String name;
private String email;
private String password;
private long contactno;
private long aadhaarno;
public Userdto(int id, String name, String email, String password, long contactno, long aadhaarno) {
	super();
	this.id = id;
	this.name = name;
	this.email = email;
	this.password = password;
	this.contactno = contactno;
	this.aadhaarno = aadhaarno;
}

public Userdto(String name, String email, String password, long contactno, long aadhaarno) {
	super();
	this.name = name;
	this.email = email;
	this.password = password;
	this.contactno = contactno;
	this.aadhaarno = aadhaarno;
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
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public long getContactno() {
	return contactno;
}
public void setContactno(long contactno) {
	this.contactno = contactno;
}
public long getAadhaarno() {
	return aadhaarno;
}
public void setAadhaarno(long aadhaarno) {
	this.aadhaarno = aadhaarno;
}
public Userdto() {
	 
}
@Override
public String toString() {
	return "Userdto [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + ", contactno="
			+ contactno + ", aadhaarno=" + aadhaarno + "]";
} 

}
