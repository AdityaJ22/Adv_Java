<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body bgcolor="lightgreen">

<center>
	<form style="margin: 90px" action="./LoginServlet" method="POST">
		
		<h2>Login</h2>
		<input name="username" required="required" type="text" placeholder="Enter a username"><br><br>
		<input name="password" required="required" type="password" placeholder="Enter a password"><br><br>
		<a href="Register.jsp">Register Here</a><br><br>
		<input type="submit" value="Log In">
	
	</form>

</center>
	

</body>
</html>