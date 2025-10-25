package com.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.service.Orderservice;
import com.service.Productservice;
import com.service.Service;
import com.userdto.Cartdto;
import com.userdto.Orderdto;
import com.userdto.Productdto;
import com.userdto.Userdto;
import com.validations.Validations;

/**
 * Servlet implementation class Userservlet
 */
public class Userservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Userservlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String action=request.getServletPath();
		 switch (action) {
		case "/new":
			insertform(request,response);
			break;
		case "/login":
			loginform(request,response);
			break;
		case "/products":
			productsform(request,response);
			break;
		case "/productlist":
		 productlistform(request,response);
		 break;
		case "/addcart":
		addcartform(request,response);
		break;
		case "/cartlist":
			cartlistform(request,response);
			break;
		case "/quantity-inc-dec":
			quantityincdecform(request,response);
		break;
		case "/placeorder":
		buynowform(request,response);
		break;
		case "/orderlanding":
			orderlandingform(request,response);
			break;
		case "/logout":
		logoutform(request,response);
		break;

		default:
			break;
		}
	}

	private void logoutform(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 request.getSession().removeAttribute("dr");
		 request.getRequestDispatcher("login").forward(request, response);
		
	}

	private void orderlandingform(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Orderservice si=new Orderservice();
		Userdto dr=	(Userdto) request.getSession().getAttribute("dr");
		List<Orderdto>jj=si.getallproducts(dr.getId());
		request.setAttribute("jj", jj);
		request.getRequestDispatcher("orderlanding.jsp").forward(request, response);
		
	}

	private void buynowform(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action= request.getParameter("action");
		Integer id=	Integer.valueOf(request.getParameter("id"));
		HttpSession jj= request.getSession();
	Userdto dr=	(Userdto) jj.getAttribute("dr");
		Orderservice si=new Orderservice();
		if(action!=null && action.equalsIgnoreCase("landing")) {
			 si.placeorder(id, 1,dr.getId());
			request.getRequestDispatcher("productlist").forward(request, response);
			return;
		}else {
			Integer quantity=	Integer.valueOf(request.getParameter("quantity"));
			si.placeorder(id, quantity,dr.getId());
			 
	List<Cartdto>oldcartlist=(List<Cartdto>) jj.getAttribute("oldcartlist");
	int index=0;
	for (Cartdto cardt : oldcartlist) {
		if(cardt.getId()==id) {
		index=	oldcartlist.indexOf(cardt);
		}
		oldcartlist.remove(index);
		jj.setAttribute("oldcartlist", oldcartlist);
		request.getRequestDispatcher("cartlist").forward(request, response);
		return;
	}
		}
		
	}

	private void quantityincdecform(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		 String action=request.getParameter("action");
		 Integer id=Integer.valueOf(request.getParameter("id"));
		 HttpSession jj= request.getSession();
List<Cartdto>cartlist=(List<Cartdto>) jj.getAttribute("oldcartlist");
	 for (Cartdto dtos : cartlist) {
		if(dtos.getId()==id) {
			if(action.equalsIgnoreCase("inc")) {
				 dtos.setQuantity(dtos.getQuantity()+1);
				 
			}else {
				dtos.setQuantity(dtos.getQuantity()-1);
			}
		}
		 
		
	}
	 
	 request.getRequestDispatcher("./cartlist").forward(request, response);
	 
	}

	private void cartlistform(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession si= request.getSession();
		List<Cartdto> newcartlist=new ArrayList<Cartdto>();
		
	List<Cartdto>cartlist=(List<Cartdto>) si.getAttribute("oldcartlist");
	
	Service jj=new Service();
	 newcartlist=jj.getallproducts(cartlist);
	 
	double totalprice=0.0;
	 for (Cartdto cartdto :newcartlist) {
		totalprice=totalprice+cartdto.getPrice()*cartdto.getQuantity();
	 }
	request.setAttribute("newcartlist",  newcartlist);
	request.setAttribute("totalprice", totalprice);
	 request.getRequestDispatcher("cartlist.jsp").forward(request, response);
	}
	private void addcartform(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	Integer id=Integer.valueOf(request.getParameter("id"));
		HttpSession li=request.getSession();
		List<Cartdto> oldcartlist=(List<Cartdto>) li.getAttribute("oldcartlist");
		 List<Cartdto> newcartlist=new ArrayList<>();
		  
		 Cartdto dto=new Cartdto();
		 if(oldcartlist!=null && !oldcartlist.isEmpty() && oldcartlist.size()>0) {
			 newcartlist=oldcartlist;
			 for (Cartdto dtos : newcartlist) {
				 if(dtos.getId()==id) {
					 request.getRequestDispatcher("exist.jsp").forward(request, response);
					 return;
				 }
			}
			 dto.setId(id);
			 dto.setQuantity(1);
			 newcartlist.add(dto);
			 li.setAttribute("oldcartlist", newcartlist);
			 request.getRequestDispatcher("/productlist").forward(request, response);
		 }else {
			 dto.setId(id);
			 dto.setQuantity(1);
			 newcartlist.add(dto);
			 li.setAttribute("oldcartlist", newcartlist);
			 request.getRequestDispatcher("/productlist").forward(request, response);
		 }

	}

	private void productlistform(HttpServletRequest request, HttpServletResponse response) {
		Productservice si=new Productservice();
		List<Productdto>mm=si.getallusers();
		request.setAttribute("mm", mm);
		try {
			request.getRequestDispatcher("landing.jsp").forward(request, response);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}

	private void productsform(HttpServletRequest request, HttpServletResponse response) {
		String nm=request.getParameter("name");
		String ca=request.getParameter("category");
		double dd= Double.parseDouble(request.getParameter("price"));
		String pi=request.getParameter("productimg");
		Productdto dto=new Productdto(nm,ca,dd,pi);
		Productservice si=new Productservice();
		si.insert(dto);
		 try {
			response.sendRedirect("productlist");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		}  

	private void loginform(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String em=request.getParameter("email");
		 String ps=request.getParameter("password");
		  
		 Service si=new Service();
		 Userdto dr=si.login(em, ps);
		 if(dr!=null) {
			request.getSession().setAttribute("dr", dr);
			request.getRequestDispatcher("productlist").forward(request, response); 
		 }else {
			  request.getRequestDispatcher("login.jsp").forward(request, response); 
		 }
		 
		 
	}

	private void insertform(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
	 
		 String nm=request.getParameter("name");
		 String em=request.getParameter("email");
		 String ps=request.getParameter("password");
		 Long co=Long.valueOf(request.getParameter("aadhaarno")); 
		 Long aa=Long.valueOf(request.getParameter("contactno")); 
  
		 String errormsg="please enter valid";
		 boolean valid=false;
		 if(nm==null || nm.isBlank() || !Validations.validateName(nm)) {
			 errormsg=errormsg+"name";
			 valid=true;
		 }
		 if(em==null || em.isBlank() || !Validations.validateEmail(em)) {
			 errormsg=errormsg+"email";
			 valid=true;
		 }
		 if(ps==null || ps.isBlank() || !Validations.validateEmail(ps)) {
			 errormsg=errormsg+"password";
			 valid=true;
		 }
		 if(!valid) {
			 Userdto dto=new Userdto();
			 dto.setName(nm);
			 dto.setEmail(em);
			 dto.setPassword(ps);
			 dto.setContactno(co);
			 dto.setAadhaarno(aa);
			 Service si=new Service();
			 si.insert(dto);
		 }else {
			 request.setAttribute("errormsg", errormsg);
			 request.setAttribute("valid", valid);
			 request.getRequestDispatcher("signup.jsp").forward(request, response);
		 }
		 
	}

}
