<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
</head>
<body bgcolor="lightyellow">
<center>
	<form style="margin: 90px" action="./RegisterServlet" method="POST">
		
		<h2>Register</h2>
		<input name="id" required="required" type="number" placeholder="Enter a Id"><br><br>
		<input name="name" required="required" type="text" placeholder="Enter a Name"><br><br>
		<input name="username" required="required" type="text" placeholder="Enter a username"><br><br>
		<input name="password" required="required" type="password" placeholder="Enter a password"><br><br>
		<input name="mobileno" required="required" type="number" placeholder="Enter a mobile no"><br><br>
		
		<input type="submit" value="Register">
	
	</form>

</center>

</body>
</html>