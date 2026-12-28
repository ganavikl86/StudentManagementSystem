<%@page import="com.dao.dto.Student"%>
<%@page import="java.util.List"%>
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
<% if(request.getAttribute("empty")!=null){
	%>
	<%=request.getAttribute("empty") %>
	<%} %>
	<% List <Student> list=null;
	if(request.getAttribute("list")!=null){
	list=(List)request.getAttribute("list");}
	%>
	<form action="delete" method="">
	<table border="1">
	<tr>
	<th>Sid</th>
	<th>Sname</th>
	<th>Phone</th>
	<th>Email</th>
	<th>Branch</th>
	<th>Location</th>
	<th>Action</th>
	</tr>
	<%
	if(list!=null){
	for(Student st:list){
	%>
	<tr>
	<td><%=st.getSid() %></td>
	<td><%=st.getSname() %></td>
	<td><%=st.getPhone() %></td>
	<td><%=st.getEmail() %></td>
	<td><%=st.getBranch() %></td>
	<td><%=st.getLocation() %></td>
	<td><button><a href="delete?sid=<%=st.getSid() %>">Delete</a></button></td>
	</tr>
	<%
	}
	}%>
	</table>
	<a href="dashboard.jsp">Back
	to dashboard</a></form>
</body>
</html>