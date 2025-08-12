<%@page import="com.Model.Employee"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Employee Details</h1><p/>
	<a href = "add_employee.html">Add Employee</a>
	<table border='1' width='100%'>
		<%
		List<Employee> employee = (List<Employee>) request.getAttribute("emps");
		for (Employee em : employee) {
		%>
		<tr>
			<td><%=em.getId()%></td>
			<td><%=em.getName()%></td>
			<td><%=em.getAddress()%></td>
			<td><%=em.getSalary()%></td>
			<td><a href = "editEmployee?emp_id=<%=em.getId()%>">Edit</a></td>
			<td><a href = "DeleteEmployee?emp_id=<%=em.getId()%>">Delete</a></td>
		</tr>
		<%
		}
		%>
	</table>
</body>
</html>