package com.servlets;

import java.io.IOException;

import com.dao.StudentDao;
import com.dao.StudentDaoImplementation;
import com.dao.dto.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/delete")
public class Delete extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int id=Integer.parseInt(req.getParameter("sid"));
	Student s=new Student();
	StudentDao st= new StudentDaoImplementation();
	s.setSid(id);
	if(st.deleteStudent(s)) {
		resp.sendRedirect("viewstudents");
	}else {
		RequestDispatcher rd=req.getRequestDispatcher("viewstudents.jsp");
		req.setAttribute("fail","Something went wrong");
		rd.forward(req, resp);
	}
	}
}
