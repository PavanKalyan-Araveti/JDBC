<!DOCTYPE html>
<%@page import="com.Model.Employee"%>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Edit Employee</h1>
	<%
	Employee emp = (Employee) request.getAttribute("emps");
	%>
	<form action="UpdateEmployee" method="post">
		<table border='1'>
			<tr>
				<td>Id:</td>
				<td><input readonly="readonly" name="emp_id" value="<%=emp.getId()%>" /></td>
			</tr>
			<tr>
				<td>Name:</td>
				<td><input name="emp_name" value="<%=emp.getName()%>" /></td>
			</tr>
			<tr>
				<td>Address:</td>
				<td><input name="emp_address" value="<%=emp.getAddress()%>" /></td>
			</tr>
			<tr>
				<td>Salary:</td>
				<td><input type='number' name="emp_salary"
					value="<%=emp.getSalary()%>" /></td>
			</tr>
			<tr>
				<td colspan="2" align="center"><input type="submit"
					value="Update Employee" />&nbsp;&nbsp;&nbsp;&nbsp;<a
					href="showEmployees">Cancel</a></td>
			</tr>
		</table>
	</form>
</body>
</html>