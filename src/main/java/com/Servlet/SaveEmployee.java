package com.Servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.Dao.EmployeeDao;
import com.Model.Employee;


@WebServlet("/saveEmployee")
public class SaveEmployee extends HttpServlet {
       private EmployeeDao dao = null;
       
       public void init(ServletConfig config) throws ServletException {
   		dao = new EmployeeDao();
   	}
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("emp_name");
		String address = request.getParameter("emp_address");
		String salary = request.getParameter("emp_salary");
		Employee emp = new Employee(name, address, Double.valueOf(salary));
		dao.saveEmployee(emp);
		response.sendRedirect("showEmployees");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
