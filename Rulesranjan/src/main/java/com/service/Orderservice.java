package com.service;

import java.util.List;

import com.userdao.Orderdao;
import com.userdto.Orderdto;

public class Orderservice {
	Orderdao dao=new Orderdao(); 
	
	public Orderservice() {
		
	}
	
	public void placeorder(int pid, int quantity,int userid ) {
		 
		dao.placeorder(pid, quantity,userid);
	}
	public List<Orderdto>getallproducts(int userid){
		 
		return dao.getallproducts(userid);
		
	}
}
