<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>   
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSTL</title>
</head>
<body>
	<c:out value="Good Evening"></c:out>
	<!-- String name="Test" -->
	<c:set var="name" value="Test"></c:set>
	<h2>${name}</h2><!-- expression lang -->
	
	<c:set var="age" value="17"></c:set>
	
	<c:if test="${age>=18}">
		<jsp:forward page="Header.jsp"></jsp:forward>
	</c:if>
	
	<c:set var="marks" value="71"></c:set>
	
	<c:choose>
		<c:when test="${marks>=90}">
				Grade A
		</c:when>
		
		<c:when test="${marks>=80}">
				Grade B
		</c:when>
		<c:when test="${marks>=70}">
				Grade C
		</c:when>
		
		<c:otherwise>
			Grade D
		</c:otherwise>
	
	</c:choose>
	
	<c:forEach var="i" begin="1" end="5" >
		<h5>${i}</h5>
	</c:forEach>
	
</body>
</html>