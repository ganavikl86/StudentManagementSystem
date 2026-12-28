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
<%if(request.getAttribute("success")!=null){ %>
<%=request.getAttribute("success") %>
<%} %>
<%Student s=null; %>
<% if(session.getAttribute("student")!=null){
s=(Student)session.getAttribute("student");
}%>
<p>Welcome <%=s.getSname() %></p>
<%if(s.getSid()==111){ %>
<a href="viewstudents">View All Students</a>
<%} %>
<a href="profile.jsp">View profile</a>
<a href="update.jsp">Update</a>
<a href="logout">Logout</a>
</body>
</html>