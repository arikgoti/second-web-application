package com.royal.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.royal.bean.StudentBean2;
import com.royal.util.DBConnection;

public class StudentDao {

	public int insertStudent(StudentBean2 sbean)
	{
		String hobbiesStr = "";
		String hobbies[] = sbean.getHobbies();
		for(int i = 0 ; i < hobbies.length;i++) 
		{
			if(i < (hobbies.length-1)) 
			{
				hobbiesStr = hobbiesStr + hobbies[i]+ ",";
			}else 
			{
				hobbiesStr = hobbiesStr + hobbies[i];
			}
		}
		System.out.println("Hobbies : " + hobbiesStr);
		
		String insertQuery = "INSERT INTO student (fullname, age, course, gender, hobbies, date_of_birth, email, address) VALUES ('"+sbean.getFullname()+"', "+sbean.getAge()+", '"+sbean.getCourse()+"', '"+sbean.getGender()+"', '"+hobbiesStr+"', '"+sbean.getDob()+"', '"+sbean.getEmail()+"', '"+sbean.getAddress()+"')";
		System.out.println(insertQuery);
		Connection conn = DBConnection.getConnection();
		Statement stmt = null;
		int rowsAffected = 0;
		
		if(conn != null)
		{
			try 
			{
				stmt = conn.createStatement();
				rowsAffected = stmt.executeUpdate(insertQuery);
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
		else
		{
			System.out.println("StudentDao - DB not connected.");
		}
		return rowsAffected;
	}

	public ArrayList<StudentBean2> getAllRecords() {
		
		ArrayList <StudentBean2> list = new ArrayList <StudentBean2> ();
		String selectQuery = "SELECT * FROM student";
		Statement stmt = null;
		ResultSet rs = null;
		StudentBean2 sbean = null;
		
		Connection conn = DBConnection.getConnection();
		if(conn != null)
		{
			try 
			{
				stmt = conn.createStatement(); 
				rs = stmt.executeQuery(selectQuery);
				
				while(rs.next())
				{
					int id = rs.getInt(1);
					String fullname = rs.getString(2);
					int age = rs.getInt(3);
					String course= rs.getString(4);
					String gender= rs.getString(5);
					String hobbiesStr= rs.getString(6);
					String dob= rs.getString(7);
					String email = rs.getString(8);
					String address = rs.getString(9);
					
					String hobbies[] = hobbiesStr.split(",");
					sbean = new StudentBean2(id, fullname, email, age, dob, gender, hobbies, course, address);
					
					list.add(sbean);
				}
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
		else
		{
			System.out.println("StudentDao -- DB not connected.");
		}
		return list;
	}

	public int deleteStudent(int id) {
		
		String deleteQuery = "DELETE FROM student WHERE id=" + id;
		System.out.println(deleteQuery);
		Connection conn = DBConnection.getConnection();
		Statement stmt = null;
		int rowsAffected = 0;
		
		if(conn != null)
		{
			try 
			{
				stmt = conn.createStatement();
				rowsAffected = stmt.executeUpdate(deleteQuery);
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
		else
		{
			System.out.println("StudentDao - DB not connected.");
		}
		return rowsAffected;
	}

	public StudentBean2 getStudent(int id) {
		
		String selectQuery = "SELECT * FROM student WHERE id=" + id;
		Statement stmt = null;
		ResultSet rs = null;
		StudentBean2 sbean = null;
		
		Connection conn = DBConnection.getConnection();
		if(conn != null)
		{
			try 
			{
				stmt = conn.createStatement(); 
				rs = stmt.executeQuery(selectQuery);
				
				rs.next();
					int id1 = rs.getInt(1);
					String fullname = rs.getString(2);
					int age = rs.getInt(3);
					String course= rs.getString(4);
					String gender= rs.getString(5);
					String hobbiesStr= rs.getString(6);
					String dob= rs.getString(7);
					String email = rs.getString(8);
					String address = rs.getString(9);
					
					String hobbies[] = hobbiesStr.split(",");
					sbean = new StudentBean2(id1, fullname, email, age, dob, gender, hobbies, course, address);
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
		else
		{
			System.out.println("StudentDao -- DB not connected.");
		}
		return sbean;
	}

	public int updateStudent(StudentBean2 sbean, int id) 
	{	
		String updateQuery = "UPDATE student SET fullname=?, age=?, course=?, gender=?, hobbies=?, date_of_birth=?, email=?, address=? WHERE id=?";
		PreparedStatement pstmt = null;
		int rowsAffected = 0;
		Connection conn = DBConnection.getConnection();
		if(conn != null)
		{
			try 
			{
				pstmt = conn.prepareStatement(updateQuery); 
				
				pstmt.setString(1, sbean.getFullname());
				pstmt.setInt(2, sbean.getAge());
				pstmt.setString(3, sbean.getCourse());
				pstmt.setString(4, sbean.getGender());
				pstmt.setString(5, sbean.getHobbiesStr());
				pstmt.setString(6, sbean.getDob());
				pstmt.setString(7, sbean.getEmail());
				pstmt.setString(8, sbean.getAddress());
				pstmt.setInt(9, id);
				System.out.println("pstmt--update : " + pstmt);
				rowsAffected = pstmt.executeUpdate();
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
		else
		{
			System.out.println("StudentDao -- DB not connected.");
		}
		return rowsAffected;
	}
}
