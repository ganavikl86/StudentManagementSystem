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
<%Student s=(Student) session.getAttribute("student");
%>
<from action="">
<table border="1">
<thead>
<tr>
<td>Sid</td>
<td>Sname</td>
<td>Phone</td>
<td>Email</td>
<td>Branch</td>
<td>Location</td>
<tr>
</tr></thead>
<tr><td><%=s.getSid() %></td>
<td><%=s.getSname() %></td>
<td><%=s.getPhone() %></td>
<td><%=s.getEmail() %></td>
<td><%=s.getBranch() %></td>
<td><%=s.getLocation() %></td>
</tr>
</table>
</body>
</html>