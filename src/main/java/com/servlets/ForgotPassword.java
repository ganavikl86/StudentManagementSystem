package com.servlets;
import java.io.IOException;
import java.io.PrintWriter;

import com.dao.StudentDao;
import com.dao.StudentDaoImplementation;
import com.dao.dto.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/forgot")
public class ForgotPassword  extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	StudentDao st=new StudentDaoImplementation();
	PrintWriter out=resp.getWriter();
	long phone=Long.parseLong(req.getParameter("phone"));
	String email=req.getParameter("email");
	String pw=req.getParameter("password");
	String cp=req.getParameter("confirm");
	Student s=st.getStudent(email,phone);
	if(s!=null) {
		if(pw.equals(cp)) {
				if(pw.equals(s.getPassword())) {
					out.print(("This password is already used"));
					RequestDispatcher rd=req.getRequestDispatcher("forgotpassword.jsp");
					req.setAttribute("fail", "This password is already used");
					rd.forward(req, resp);
				}else {
					s.setPassword(pw);
					if(st.updateStudent(s)) {
//						out.print("Password updated");
						RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
						req.setAttribute("success", "Password updated");
						rd.forward(req, resp);
		}else {
//					out.print("Failed to update");
			RequestDispatcher rd=req.getRequestDispatcher("forgotpassword.jsp");
			req.setAttribute("fail", "Failed to update");
			rd.forward(req, resp);
			}
		}
	}else {
//				out.print("Password mismatch");
		RequestDispatcher rd=req.getRequestDispatcher("forgotpassword.jsp");
		req.setAttribute("fail", "Password mismatch");
		rd.forward(req, resp);
	}
}else {
//	out.print("User not found");
	RequestDispatcher rd=req.getRequestDispatcher("forgotpassword.jsp");
	req.setAttribute("fail", "User not found");
	rd.forward(req, resp);
}
}
}
