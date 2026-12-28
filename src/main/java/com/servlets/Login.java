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
import jakarta.servlet.http.HttpSession;
@WebServlet("/login")
public class Login extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		StudentDao st=new StudentDaoImplementation();
		long phone=Long.parseLong(req.getParameter("phone"));
		String password=req.getParameter("password");
		Student s=st.getStudent(phone, password);
		PrintWriter out=resp.getWriter();
		HttpSession session=req.getSession(true);//With true it creates  new session object.
				
		if(s!=null) {
//			out.print("Login successfully");
			RequestDispatcher rd=req.getRequestDispatcher("dashboard.jsp");
			req.setAttribute("success","Login Successfully");
//			req.setAttribute("student", s);
			session.setAttribute("student", s);
			
			rd.forward(req, resp);
		}else {
//			out.print("Login failed");
			RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
			req.setAttribute("fail", "Login failed");
			rd.forward(req, resp);
		}

		
	}
		
	}


