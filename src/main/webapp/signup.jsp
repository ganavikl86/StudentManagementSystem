<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="style.css">
<title>Insert title here</title>
</head>
<body>
<%if(request.getAttribute("fail")!=null){ %>
<%=request.getAttribute("fail") %>
<%} %>
<%if(request.getAttribute("wrong_password")!=null){%>
<%=request.getAttribute("wrong_password") %>
<%} %>
<form action="signup" method="post">
<input type="text" name="name" placeholder="Enter name"><br><br>
<input type="tel" name="phone" placeholder="Enter phone number"><br><br>
<input type="email" name="email" placeholder="Enter email"><br><br>
<input type="text" name="branch" placeholder="Enter branch"><br><br>
<input type="text" name="location" placeholder="Enter location"><br><br>
<input type="password" name="password" placeholder="Enter password"><br><br>
<input type="text" name="confirm" placeholder="confirm"><br><br>
<input type="submit" value="signup">
<a href="login.jsp">already have account?</a>
</form>
</body>
</html>