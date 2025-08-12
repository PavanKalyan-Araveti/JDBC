package com.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.Model.Employee;

public class EmployeeDao {
	private static Connection connection = null;

	private Connection getConnection() throws SQLException {
		if (connection == null) {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			} catch (ClassNotFoundException ex) {
				System.out.println(ex.getMessage());
			}
			String url = "jdbc:mysql://localhost:3306/myworkbench";
			String user = "root";
			String password = "mysql123";
			connection = DriverManager.getConnection(url, user, password);
		}
		return connection;
	}

	public List<Employee> getEmployees() {
		List<Employee> employees = new ArrayList<Employee>();
		try (Statement statement = getConnection().createStatement();
				ResultSet resultSet = statement.executeQuery("select * from employee");) {
			while (resultSet.next()) {
				Long id = resultSet.getLong("id");
				String name = resultSet.getString("name");
				String address = resultSet.getString("address");
				Double salary = resultSet.getDouble("salary");
				Employee emp = new Employee(id, name, address, salary);
				employees.add(emp);
			}
		} catch (SQLException ex) {
			System.out.println(ex.getMessage());
		}
		return employees;
	}
	
	public void saveEmployee(Employee emp) {
		try (PreparedStatement preparedStatement = getConnection().prepareStatement("insert into employee(name, address, salary) values(?,?,?)");) {
			preparedStatement.setString(1, emp.getName());
			preparedStatement.setString(2, emp.getAddress());
			preparedStatement.setDouble(3, emp.getSalary());
			preparedStatement.execute();
			}
		catch(SQLException ex) {
			System.out.println(ex.getMessage());
		}
	}
	
	public void deleteEmployee(Long id) {
		try (PreparedStatement preparedStatement = getConnection().prepareStatement("delete from employee where id = ?");) {
			preparedStatement.setLong(1, id);
			preparedStatement.execute();
			}
		catch(SQLException ex) {
			System.out.println(ex.getMessage());
		}
	}
	
	public Employee getEmployee(Long ide) {
		   Employee emp = null;
		try (PreparedStatement preparedStatement = getConnection().prepareStatement("select * from employee where id = ?");) {
			preparedStatement.setLong(1, ide);
			ResultSet resultSet = preparedStatement.executeQuery();
			resultSet.next();
			String name = resultSet.getString("name");
			String address = resultSet.getString("address");
			Double salary = resultSet.getDouble("salary");
			emp = new Employee(ide, name, address, salary);
			}
		 catch (SQLException ex) {
			System.out.println(ex.getMessage());
		}
		return emp;
	}
	
	public void updateEmployee(Employee emp) {
		try (PreparedStatement preparedStatement = getConnection().prepareStatement("UPDATE employee SET name = ?, address = ?, salary = ? WHERE id = ?")) {
			preparedStatement.setString(1, emp.getName());
			preparedStatement.setString(2, emp.getAddress());
			preparedStatement.setDouble(3, emp.getSalary());
			preparedStatement.setDouble(4, emp.getId());
			preparedStatement.execute();
			}
		catch(SQLException ex) {
			System.out.println(ex.getMessage());
		}
	}
	

	public void closeConnection() {
		try {
			connection.close();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	
	

}
