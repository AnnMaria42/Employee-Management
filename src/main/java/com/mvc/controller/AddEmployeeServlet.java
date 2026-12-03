package com.mvc.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mvc.dao.EmployeeDAO;
import com.mvc.model.Employee;
@WebServlet("/AddEmployeeServlet")
public class AddEmployeeServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	private EmployeeDAO dao;
	
	public void init() throws ServletException{
		dao = new EmployeeDAO();
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("empName");
		String department = request.getParameter("empDept");
		double salary = Double.parseDouble(request.getParameter("empSalary"));
		
		Employee employee = new Employee(name,department,salary);
		dao.addEmployee(employee);
		response.sendRedirect("ListEmployeeServlet");
	}
}
