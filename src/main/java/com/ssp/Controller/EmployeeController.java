package com.ssp.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ssp.Entity.Employee;
import com.ssp.Service.IEmployeeService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/Employee-Api")
public class EmployeeController {

	@Autowired
	private IEmployeeService service;

	@PostMapping("/register-Emp")
	public ResponseEntity<String> createNewEmployee(@Valid @RequestBody Employee e) {

		System.out.println("EmployeeController.createNewEmployee()");

		String details = service.insertEmployeeDetails(e);
		System.out.println(details);
		return new ResponseEntity<String>(details, HttpStatus.OK);

	}

	@GetMapping("/getAllEmployee")
	public ResponseEntity<List<Employee>> fetchAllEmplyees() {
		System.out.println("EmployeeController.fetchAllEmplyees()");

		List<Employee> employees = service.viewAllEmployees();

		employees.forEach(S -> {
			System.out.println(S);
		});

		return new ResponseEntity<List<Employee>>(employees, HttpStatus.OK);
	}

	@GetMapping("/getEmployeeById/{id}")
	public ResponseEntity<Optional<Employee>> fetchEmployeeById(@PathVariable Integer id) {

		System.out.println("EmployeeController.fetchEmployeeById()");

		Optional<Employee> viewEmployeeByID = service.viewEmployeeByID(id);

		viewEmployeeByID.stream().forEach(System.out::println);

		return new ResponseEntity<Optional<Employee>>(viewEmployeeByID, HttpStatus.OK);
	}

	@DeleteMapping("/removeById/{id}")
	public ResponseEntity<String> vanishById(@PathVariable Integer id) {

		System.out.println("EmployeeController.vanishById()");

		String deleteEmployeeById = service.deleteEmployeeById(id);

		System.out.println(deleteEmployeeById);

		return new ResponseEntity<String>(deleteEmployeeById, HttpStatus.OK);
	}

	@PutMapping("/updateEmp/{id}")
	public ResponseEntity<Employee> updateDetails(@PathVariable Integer id, @Valid @RequestBody Employee e) {
		System.out.println("EmployeeController.updateDetails()");

		Employee updateEmployee = service.updateEmployee(id, e);

		System.out.println(updateEmployee);
		
		return new ResponseEntity<Employee>(updateEmployee, HttpStatus.OK);
	}
}
