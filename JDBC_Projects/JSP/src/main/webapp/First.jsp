<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*"%>
<%@ include file="Header.jsp" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSP</title>
</head>
<body>
<!-- Scriplet Tag -->
<%
		//PrintWriter out = response.getWriter();
		//Implicit Objects
		out.print("<h1>Hii</h1>");
		String username=request.getParameter("username");
		out.print("<h3>"+username+"</h3>");
%>

<!-- Expression Tag -->
<%="Good Evening..." %><br>

<!-- Declarative Tag -->
<%!
	int data=10;
	int square(int no)
	{
		return no*no;
	}

%>
<%="Data"+data %><br>
<%=square(10) %>

</body>
</html>