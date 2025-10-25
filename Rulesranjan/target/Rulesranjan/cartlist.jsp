<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
    <%@ page isELIgnored = "false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.9.2/dist/umd/popper.min.js" integrity="sha384-IQsoLXl5PILFhosVNubq5LC7Qb9DXgDA9i+tQ8Zj3iwWAwPtgFTxbJ8NT4GN1R8p" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.min.js" integrity="sha384-cVKIPhGWiC2Al4u+LWgxfKTRIcfu0JTxR+EQDz/bgldoEyl4H0zUF0QKbrJ0EcQF" crossorigin="anonymous"></script>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" integrity="sha512-DTOQO9RWCH3ppGqcWaEA1BIZOC6xxalwEsw9c2QQeAIftl+Vegovlnee1c9QX4TctnWMn13TZye+giMm8e2LwA==" crossorigin="anonymous" referrerpolicy="no-referrer" />

</head>
<body>
<%@ include file="index.jsp" %>
<h1>totalPrice:${totalprice}</h1>
<table class="table">
  <thead>
    <tr>
      <th scope="col">Name</th>
      <th scope="col">Category</th>
      <th scope="col">Price</th>
      <th scope="col">Buynow</th>
      <th scope="col">cancel</th>
    </tr>
  </thead>
  <tbody>
  <c:forEach var="product" items="${newcartlist}" >
    <tr>
      <th scope="row">${product.name}</th>
      <td>${product.category}</td>
      <td>${product.price}</td>
      <td>ok</td>
            <td>
            <form action="order-now" method="post" class="form-inline">

							<div class="form-group d-flex justify-content-between">
								<a class="btn bnt-sm btn-incre"
									href="quantity-inc-dec?action=inc&id=${product.id}"><i
									class="fas fa-plus-square"></i> </a> <input type="text"
									name="quantity" class="form-control"
									value="${product.quantity}" readonly>


								<c:if test="${product.quantity>=1}">
									<a class="btn btn-sm btn-decre"
										href="quantity-inc-dec?action=dec&id=${product.id}"><i
										class="fas fa-minus-square"></i> </a>
								</c:if>
								 <a class="btn btn-primary" href="placeorder?quantity=${product.quantity}&id=${product.id}" role="button">buy</a>
							</div>

						</form>
             </td>
    </tr>
    </c:forEach>
    </tbody>
    </table>
</body>
</html>