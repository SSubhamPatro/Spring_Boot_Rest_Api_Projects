package com.ssp.Repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ssp.Entity.Employee;

public interface IEmployeeRepositry extends JpaRepository<Employee, Integer> {

}
