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
<%if(request.getAttribute("success")!=null){ %>
<%=request.getAttribute("success") %>
<%} %>
<%if(request.getAttribute("fail")!=null){ %>
<%=request.getAttribute("fail") %>
<%} %>
<form action="login" method="post">
<input type="tel" name="phone" placeholder="Enter phone">
<input type="text" name="password" placeholder="Enter password">
<input type="submit" value="Login">
<a href="signup.jsp">Don't have account</a>
<a href="forgotpassword.jsp">forgot password ?</a>
</form>
</body>
</html>