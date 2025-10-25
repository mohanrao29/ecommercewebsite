package com.service;

import java.util.List;

import com.userdao.Productdao;
import com.userdao.Userdao;
import com.userdto.Cartdto;
import com.userdto.Userdto;

public class Service {
	Userdao dao=new Userdao();
	public void insert(Userdto dto) {
	 
	dao.insert(dto);
	}
	public Userdto login(String email,String password) {
		return dao.login(email, password);
		 
	}
	public List<Cartdto>getallproducts(List<Cartdto> oldcartlist){
		Productdao dao=new Productdao();
		return dao.getallproducts(oldcartlist) ;
		
	}
}
