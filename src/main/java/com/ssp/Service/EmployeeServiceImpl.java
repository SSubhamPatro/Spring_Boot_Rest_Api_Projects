package com.ssp.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ssp.Entity.Employee;
import com.ssp.Repositry.IEmployeeRepositry;

@Service
public class EmployeeServiceImpl implements IEmployeeService {

	@Autowired
	private IEmployeeRepositry erepo;

	@Override
	public String insertEmployeeDetails(Employee e) {

		Integer id = erepo.save(e).getId();

		return "Employee Is Saved In This: " + id;
	}

	@Override
	public List<Employee> viewAllEmployees() {

		return erepo.findAll();
	}

	@Override
	public Optional<Employee> viewEmployeeByID(Integer id) {
		Optional<Employee> byId = erepo.findById(id);

		byId.ifPresent(employee -> System.out.println("Id Details Are Present " + employee));

		return byId;
	}

	@Override
	public String deleteEmployeeById(Integer id) {

		if (erepo.existsById(id)) {
			erepo.deleteById(id);
		}

		return "Id Is Deleted From The DB: " + id;
	}

	@Override
	public Employee updateEmployee(Integer id, Employee emp) {

		if (erepo.existsById(id)) {
			emp.setId(id);
			return erepo.save(emp);
		} else {
			throw new RuntimeException("Employee Not Found With ID: " + id);

		}
	}
}
