package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import com.dao.StudentDao;
import com.dao.StudentDaoImplementation;
import com.dao.dto.Student;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/signup")
public class Signup  extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Student s=new Student();
		StudentDao st=new StudentDaoImplementation();
//		String name=req.getParameter("name");
//		s.setSname(name);
		s.setSname(req.getParameter("name"));
//		long phone=Long.parseLong(req.getParameter("phone"));
//		s.setPhone(phone);
		s.setPhone((Long.parseLong(req.getParameter("phone"))));
		s.setEmail(req.getParameter("email"));
		s.setBranch(req.getParameter("branch"));
		s.setLocation(req.getParameter("location"));
		String password=req.getParameter("password");
		String confirm=req.getParameter("confirm");
		PrintWriter out=resp.getWriter();
		if(password.equals(confirm)) {
			s.setPassword(password);
			if(st.insertStudent(s)) {
				out.print("Signup successfully completed");
				RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
//				to store key and value  use setattribute method
				req.setAttribute("success", "Signup successfully....");
				rd.forward(req, resp);
			}else {
			out.print("Signup failed");
			RequestDispatcher rd=req.getRequestDispatcher("signup.jsp");
			req.setAttribute("fail", "Signup failed....");
			rd.forward(req, resp);
		}
		
		
		
	}else {
		out.print("Password mismatch");
		RequestDispatcher rd=req.getRequestDispatcher("signup.jsp");
		req.setAttribute("wrong_password", "password mismatch....");
		rd.forward(req, resp);
	}
		
	}

}

