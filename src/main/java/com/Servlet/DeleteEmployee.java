package com.Servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.Dao.EmployeeDao;


@WebServlet("/DeleteEmployee")
public class DeleteEmployee extends HttpServlet {
	private EmployeeDao dao = null;
    
    public void init(ServletConfig config) throws ServletException {
		dao = new EmployeeDao();
	}
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id = request.getParameter("emp_id");
		dao.deleteEmployee(Long.valueOf(id));
		response.sendRedirect("showEmployees");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
