package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.dao.dto.Student;
import com.studentapp.connectors.Connect;

public class StudentDaoImplementation implements StudentDao {
	Connection con=null;
	public StudentDaoImplementation() {
		con=Connect.getConnect();
	}

	@Override
	public boolean insertStudent(Student s) {
		String query="insert into student values(0,?,?,?,?,?,?,sysdate())";
		PreparedStatement ps=null;
		int res=0;
		try {
			ps=con.prepareStatement(query);
//			String name=s.getSname();
//			ps.setString(1, name);
			ps.setString(1,s.getSname());
			ps.setLong(2, s.getPhone());
			ps.setString(3, s.getEmail());
			ps.setString(4,s.getBranch());
			ps.setString(5, s.getLocation());
			ps.setString(6, s.getPassword());
			res=ps.executeUpdate();
			
			
		} catch (SQLException e) {

			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (res>0)
			return true;
		else
		return false;
	}

	@Override
	public boolean updateStudent(Student s) {
		// TODO Auto-generated method stub
		String query="update student set sname=?,phone=?,email=?,branch=?,location=?,password=? where sid=?";
		PreparedStatement ps=null;
		int res=0;
		
		try {
			ps=con.prepareStatement(query);
//			String name=s.getSname();
//			ps.setString(1,name);
			
			ps.setString(1,s.getSname());
			ps.setLong(2, s.getPhone());
			ps.setString(3, s.getEmail());
			ps.setString(4,s.getBranch());
			ps.setString(5, s.getLocation());
			ps.setString(6, s.getPassword());
			ps.setInt(7, s.getSid());
			res=ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}if(res>0)
			return true;
		else
		return false;
	}

	@Override
	public boolean deleteStudent(Student s) {
	
		String query="delete from student where sid=?";
		PreparedStatement ps=null;
		int res=0;
		try {
			ps=con.prepareStatement(query);
			
			ps.setInt(1, s.getSid());
			res=ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}if(res>0) {
			return true;
		}
		return false;
	}

	@Override
	public Student getStudent(long phone, String password) {
		// TODO Auto-generated method stub
		String query="select * from student where phone=? and password=?";
		PreparedStatement ps=null;
		ResultSet rs=null;
		Student s=null;
		try {
			ps=con.prepareStatement(query);
			ps.setLong(1, phone);
			ps.setString(2,password);
			rs=ps.executeQuery();
			while(rs.next()) {
				s=new Student();
//				int id=rs.getInt("sid");
//				s.setSid(id);
				s.setSid(rs.getInt("sid"));
				s.setSname(rs.getString("sname"));
				s.setPhone(rs.getLong("phone"));
				s.setEmail(rs.getString("email"));
				s.setBranch(rs.getString("branch"));
				s.setLocation(rs.getString("location"));
				s.setPassword(rs.getString("password"));
				s.setDate(rs.getString("date"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return s;
	}

	@Override
	public Student getStudent(String email, long phone) {
		String query="select * from student where phone=? and email=?";
		 PreparedStatement ps=null;
		ResultSet rs=null;
		Student s=null;
		try {
			ps=con.prepareStatement(query);
			ps.setLong(1, phone);
			ps.setString(2,email);
			rs=ps.executeQuery();
			while(rs.next()) {
				s=new Student();
				s.setSid(rs.getInt("sid"));
				s.setSname(rs.getString("sname"));
				s.setPhone(rs.getLong("phone"));
				s.setEmail(rs.getString("email"));
				s.setBranch(rs.getString("branch"));
				s.setLocation(rs.getString("location"));
				s.setPassword(rs.getString("password"));
				s.setDate(rs.getString("date"));
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return s;
	}

	@Override
	public List<Student> getStudent() {
	String query="Select * from student where sid!=1";
	PreparedStatement ps=null;
	ResultSet rs=null;
	Student s=null;
	ArrayList<Student> al=new ArrayList<Student>();
	try {
		ps=con.prepareStatement(query);
		rs=ps.executeQuery();
		while(rs.next()) {
			s=new Student();
			s.setSid(rs.getInt("sid"));
			s.setSname(rs.getString("sname"));
			s.setPhone(rs.getLong("phone"));
			s.setEmail(rs.getString("email"));
			s.setBranch(rs.getString("branch"));
			s.setLocation(rs.getString("location"));
			s.setPassword(rs.getString("password"));
			s.setDate(rs.getString("date"));
			al.add(s);
		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		return al;
	}

}
