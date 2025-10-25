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
<table class="table">

  <thead>
    <tr>
      <th scope="col">oid</th>
      <th scope="col">pid</th>
      <th scope="col">productname</th>
      <th scope="col">date</th>
       <th scope="col">quantity</th>
    </tr>
  </thead>
  <tbody>
  <c:forEach var="Orderdto" items="${jj}"> 
    <tr>
      <td>${Orderdto.oid }</td>
      <td>${Orderdto.pid}</td>
      <td>${Orderdto.productname}</td>
       <td>${Orderdto.date}</td>
         <td>${Orderdto.quantity}</td>
       
    </tr>
    </c:forEach>
    </tbody>
    </table>
    
</body>
</html>