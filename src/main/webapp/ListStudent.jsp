<%@page import="java.util.ArrayList"%>
<%@page import="com.royal.bean.StudentBean2"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.1.3/dist/css/bootstrap.min.css" integrity="sha384-MCw98/SFnGE8fJT3GXwEOngsV7Zt27NXFoaoApmYm81iuXoPkFOJwJ8ERdknLPMO" crossorigin="anonymous">
</head>
<body>
	<div style="textAlign : 'center'">
		<h2>ALL RECORDS OF STUDENTS</h2>
		${deleteSuccess} 
		${deleteError}
	</div>
	<br>
	<%
		ArrayList <StudentBean2> list = (ArrayList <StudentBean2>) request.getAttribute("list");
	%>
	<table class="table">
		<thead>
			<tr>
				<th>ID</th>
				<th>NAME</th>
				<th>AGE</th>
				<th>COURSE</th>
				<th>GENDER</th>
				<th>HOBBIES</th>
				<th>DOB</th>
				<th>EMAIL</th>
				<th>ADDRESS</th>
				<th>ACTION</th>
			</tr>
		</thead>
		<tbody>
			<%
				if(list != null && !list.isEmpty()) {
					for(StudentBean2 s : list) {
			%>
			<tr>
				<td><%= s.getId() %></td>
				<td><%= s.getFullname() %></td>
				<td><%= s.getAge() %></td>
				<td><%= s.getCourse() %></td>
				<td><%= s.getGender() %></td>
				<td><%= s.getHobbiesStr() %></td>
				<td><%= s.getDob() %></td>
				<td><%= s.getEmail() %></td>
				<td><%= s.getAddress() %></td>
				<td>
					<form action="editstudent" method="post" style="display:inline"> 
						<input type="hidden" name="id" value="<%=s.getId()%>"/>
						<button type="submit" class="btn btn-primary" onclick="return confirm('Are you sure you want to edit this record?');">EDIT</button>
					</form>
					|
					<form action="deletestudent" method="post" style="display:inline"> 
						<input type="hidden" name="id" value="<%=s.getId()%>"/>
						<button type="submit" class="btn btn-danger>" onclick="return confirm('Are you sure you want to delete this record?');">DELETE</button>
					</form>
				</td>
			</tr>
			<%
				} }
				else {
			%>
			<h2>NO RECORD FOUND.</h2>
			<% } %>
		</tbody>
	</table>
</body>
</html>