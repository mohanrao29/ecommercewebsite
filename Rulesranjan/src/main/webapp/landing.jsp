<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page isELIgnored = "false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.9.2/dist/umd/popper.min.js" integrity="sha384-IQsoLXl5PILFhosVNubq5LC7Qb9DXgDA9i+tQ8Zj3iwWAwPtgFTxbJ8NT4GN1R8p" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.min.js" integrity="sha384-cVKIPhGWiC2Al4u+LWgxfKTRIcfu0JTxR+EQDz/bgldoEyl4H0zUF0QKbrJ0EcQF" crossorigin="anonymous"></script>
 
</head>
<body>
<%@ include file="index.jsp" %>
<div class="container">
 <div class="row">
 <c:forEach var="product" items="${mm}">  
 <div class="col-md-3">
 <div class="card" style="width: 16rem;">
  <img src="product-image/${product.productimg}" class="card-img-top" alt="...">
  <div class="card-body">
    <p class="card-text">${product.name}</p>
    <p class="card-text">${product.category}</p>
    <p class="card-text">${product.price}</p>
  </div>
  <div class="d-flex justify-content-around">
   <a href="addcart?id=${product.id}" class="btn btn-dark">Add to Cart</a>
    <a href="placeorder?action=landing&id=${product.id}" class="btn btn-dark">buynow</a>
  </div>
</div>

</div>
</c:forEach> 
</div>
</div>
</body>
</html>