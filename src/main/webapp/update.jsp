<%@page import="com.dao.dto.Student"%>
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
<%Student s=null;
if(session.getAttribute("student")!=null){
s=(Student)session.getAttribute("student");
}%>
<%if(request.getAttribute("fail")!=null){ %>
<%=request.getAttribute("fail") %>
<%} %>
<form action="update" method="post">
<input type="text" name="name" value="<%=s.getSname()%>">
<input type="text" name="branch" value="<%=s.getBranch()%>">
<input type="text" name="loc" value="<%=s.getLocation()%>">
<input type="submit" value="update">
<a href=dashboard.jsp>Back</a>
</form>
</body>
</html>