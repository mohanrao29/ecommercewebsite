package com.service;

import java.util.List;

import com.userdao.Productdao;
import com.userdto.Cartdto;
import com.userdto.Productdto;

public class Productservice {
	public void insert(Productdto dto) {
		Productdao dao=new Productdao();
		dao.insert(dto);
	}
	public List<Productdto>getallusers(){
		Productdao dao=new Productdao();
		
		return dao.getallusers();
		
	}
	public List<Cartdto>getallproducts(List<Cartdto>oldcartlist){
		Productdao dao=new Productdao();
		return dao.getallproducts(oldcartlist) ;
		
	}
}
