package com.Servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.Dao.EmployeeDao;
import com.Model.Employee;

/**
 * Servlet implementation class ShowEmployees
 */
@WebServlet("/showEmployees")
public class GetAllEmployees extends HttpServlet {
	private EmployeeDao dao = null;
	public void init(ServletConfig config) throws ServletException {
		dao = new EmployeeDao();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Employee> employees = dao.getEmployees();
		request.setAttribute("emps", employees);
	    request.getRequestDispatcher("show_employees.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	
	public void destroy() {
		dao.closeConnection();
	}

}
