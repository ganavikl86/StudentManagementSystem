package com.servlets;

import java.io.IOException;
import java.util.List;

import com.dao.StudentDao;
import com.dao.StudentDaoImplementation;
import com.dao.dto.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/viewstudents")
public class ViewStudents  extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	StudentDao st=new StudentDaoImplementation();
	List<Student> list=st.getStudent();
	if(list!=null) {
		RequestDispatcher rd=req.getRequestDispatcher("viewstudents.jsp");
		req.setAttribute("list",list);
		rd.forward(req, resp);
	}else {
		RequestDispatcher rd=req.getRequestDispatcher("viewstudents.jsp");
		req.setAttribute("empty","No student found");
		rd.forward(req, resp);
	}
}
}
