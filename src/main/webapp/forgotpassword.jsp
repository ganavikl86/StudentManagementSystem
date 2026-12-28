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
<form action="forgot" method="post">
<input type="tel" name="phone" placeholder="Enter phone number"><br><br>
<input type="email" name="email" placeholder="Enter email"><br><br>
<input type="password" name="password" placeholder="Enter new password"><br><br>
<input type="text" name="confirm" placeholder="confirm new password"><br><br>
<input type="submit" value="Reset">
<a href="login.jsp">Back</a>
</form>
</body>
</html>