package com.userdao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.connection.Connectionp;
import com.userdto.Cartdto;
import com.userdto.Productdto;
 

public class Productdao {
	Connection con=Connectionp.getconnection();
	public void insert(Productdto dto) {
		try {
		String sql="insert into product(name,category,price,productimg) values(?,?,?,?)";
		PreparedStatement ps=con.prepareStatement(sql);
		 ps.setString(1, dto.getName());
		 ps.setString(2, dto.getCategory());
		 ps.setDouble(3, dto.getPrice());
		 ps.setString(4, dto.getProductimg());
		 ps.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}
		}
	public List<Productdto>getallusers(){
		List<Productdto>li=new ArrayList<>();
		Productdto dto=new Productdto();
		try {
		String sql="select * from product";
		PreparedStatement ps=con.prepareStatement(sql);
		ResultSet rs=ps.executeQuery();
		 while(rs.next()) {
			 dto=new Productdto(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4),rs.getString(5));
			 li.add(dto);
		 }
		}catch(Exception e){
			e.printStackTrace();
		}
		return li;
		
	}
	   
	public List<Cartdto>getallproducts(List<Cartdto>oldcartlist){
		List<Cartdto>cartlist=new ArrayList<>();
		String sql="select * from product where id=?";
		try {
			PreparedStatement ps=con.prepareStatement(sql);
			for (Cartdto dtos : oldcartlist) {
				ps.setInt(1, dtos.getId());
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					Cartdto dto=new Cartdto();	
					dto.setId(rs.getInt(1));
					dto.setName(rs.getString(2));
					dto.setCategory(rs.getString(3));
					dto.setPrice(rs.getDouble(4));
					dto.setProductimg(rs.getString(5));
					dto.setQuantity(dtos.getQuantity());
					cartlist.add(dto);
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return cartlist;
		
	}
	}

