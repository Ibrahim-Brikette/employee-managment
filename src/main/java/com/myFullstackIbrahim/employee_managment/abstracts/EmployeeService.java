package com.myFullstackIbrahim.employee_managment.abstracts;

import com.myFullstackIbrahim.employee_managment.dtos.EmployeeCreate;
import com.myFullstackIbrahim.employee_managment.dtos.EmployeeUpdate;
import com.myFullstackIbrahim.employee_managment.entities.Employee;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface EmployeeService {
    Employee createOne(EmployeeCreate employee);

    Employee findOne(UUID employeeId);

    Page<Employee> findAll(int page, int size);

    void deleteEmployee(UUID employeeId);

    Employee updateEmployee(UUID employeeId, EmployeeUpdate employee);
}
