package com.ssp.Service;

import java.util.List;
import java.util.Optional;

import com.ssp.Entity.Employee;

public interface IEmployeeService {
   String insertEmployeeDetails(Employee e);
   List<Employee>viewAllEmployees();
   Optional<Employee>viewEmployeeByID(Integer id);
   String deleteEmployeeById(Integer id);
   Employee updateEmployee(Integer id,Employee emp);
}
