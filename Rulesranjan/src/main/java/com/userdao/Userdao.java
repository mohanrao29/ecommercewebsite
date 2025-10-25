package com.userdao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.connection.Connectionr;
import com.userdto.Userdto;

public class Userdao {
Connection con=Connectionr.getconnection();
public void insert(Userdto dto) {
try {
String sql="insert into ysrg(name,email,password,contactno,aadhaarno) values(?,?,?,?,?)";
PreparedStatement ps=con.prepareStatement(sql);
 ps.setString(1, dto.getName());
 ps.setString(2, dto.getEmail());
 ps.setString(3, dto.getPassword());
 ps.setLong(4, dto.getContactno());
 ps.setLong(5, dto.getAadhaarno());
 ps.executeUpdate();
}catch(Exception e){
	e.printStackTrace();
}
}
public Userdto login(String email,String password) {
	 Userdto dto=new Userdto();
	try {
	String sql="select * from ysrg where email=? and password=?";
	PreparedStatement ps=	con.prepareStatement(sql);
	ps.setString(1, email);
	ps.setString(2, password);
	ResultSet rs=ps.executeQuery();
	 while(rs.next()) {
		 dto.setId(rs.getInt(1));
		 dto.setName(rs.getString(2));
	 }
	}catch(Exception e){
		e.printStackTrace();
	}
	return dto;
	
}
}
