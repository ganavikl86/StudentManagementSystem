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
import jakarta.servlet.http.HttpSession;
@WebServlet("/update")
public class Update  extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	StudentDao st=new StudentDaoImplementation();
	HttpSession session=req.getSession(false);
	Student s=(Student)session.getAttribute("student");
	s.setSname(req.getParameter("name"));
	s.setBranch(req.getParameter("branch"));
	s.setLocation(req.getParameter("loc"));
	if(st.updateStudent(s)) {
		RequestDispatcher rd=req.getRequestDispatcher("dashboard.jsp");
		req.setAttribute("success", "update successfully");
		rd.forward(req,resp);
	}else {
		RequestDispatcher rd=req.getRequestDispatcher("update.jsp");
		req.setAttribute("fail","update failed");
		rd.forward(req, resp);
		
	}
}
}
