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
@WebServlet("/editEmployee")
public class GetEmployee extends HttpServlet {
	private EmployeeDao dao = null;
	public void init(ServletConfig config) throws ServletException {
		dao = new EmployeeDao();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id = request.getParameter("emp_id");
		Employee emp = dao.getEmployee(Long.valueOf(id));
		request.setAttribute("emps", emp);
	    request.getRequestDispatcher("/edit_employee.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	
	public void destroy() {
		dao.closeConnection();
	}

}
