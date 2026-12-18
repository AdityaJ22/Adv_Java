<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
</head>
<body>
<h2>Home</h2>
<c:set var="login" value="${login}"></c:set>
<c:out value="${login}"></c:out>

<c:choose>
	<c:when test="${login==null||login=" "}">
	
	<jsp:forward page="Error.jsp"></jsp:forward>
		
	</c:when>
	<c:when test="">
	
		
	</c:when>
	
</c:choose>
</body>
</html>