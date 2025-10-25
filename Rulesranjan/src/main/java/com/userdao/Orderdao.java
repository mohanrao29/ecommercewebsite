package com.userdao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.connection.Connectionp;
import com.userdto.Orderdto;
import com.userdto.Productdto;

public class Orderdao {
	Connection con=Connectionp.getconnection();
public void placeorder(int pid, int quantity,int userid ) {
	Orderdto dto=new Orderdto(); 
	try {
	String sql="select name from product where id=?";
	PreparedStatement ps=con.prepareStatement(sql);
	ps.setInt(1, pid);
	ResultSet rs=ps.executeQuery();
	String productname="";
	while(rs.next()){
		productname=rs.getString(1);	
	}
	 String query="insert into orders (pid,productname,date,quantity,userid) values(?,?,?,?,?)";

PreparedStatement pst=con.prepareStatement(query);
	 pst.setInt(1, pid);
	 pst.setString(2, productname);
	 pst.setString(3, LocalDateTime.now().toString());
	 pst.setInt(4, quantity);
	 pst.setInt(5, userid);
int norecords=pst.executeUpdate();
	}catch(Exception e){
		e.printStackTrace();
	}
}
public List<Orderdto>getallproducts(int userid ){
	List<Orderdto>li=new ArrayList<>();
	try {
		String sql="select * from orders where userid=?";
		PreparedStatement ps=con.prepareStatement(sql);
		
		ps.setInt(1, userid);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			Orderdto dto=new Orderdto(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getString(4),rs.getInt(5));
			li.add(dto);
		}
	}catch(Exception e){
		e.printStackTrace();
	}
	System.out.println("userid : "+userid+" Order List : "+li);
	return li;
	
}
}
