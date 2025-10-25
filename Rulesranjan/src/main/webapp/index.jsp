<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ page isELIgnored = "false" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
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
 
  <nav class="navbar navbar-expand-lg navbar-light bg-primary">
   <a class="navbar-brand" href="#">Navbar</a>
    <div class="ms-auto">
    <c:if test="${dr!=null}"> 
      <a class="navbar-brand" href="product.jsp">products</a>
       <a class="navbar-brand" href="#">home</a>
<a class="navbar-brand" href="cartlist"> <span> ${oldcartlist.size()}</span>cart</a> 
       <a class="navbar-brand" href="orderlanding">orders</a>
       <span><c:out value="${dr.name}"></c:out> </span>
       <a class="navbar-brand" href="logout">logout</a>
       </c:if>
       <c:if test="${dr==null}">   
       <a class="navbar-brand" href="signup.jsp">signup</a>
      <a class="navbar-brand" href="login.jsp">login</a>
      </c:if>
    </div>
  </nav>
 
</body>
</html>