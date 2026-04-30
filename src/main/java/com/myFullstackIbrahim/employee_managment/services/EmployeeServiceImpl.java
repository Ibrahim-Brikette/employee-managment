package com.myFullstackIbrahim.employee_managment.services;

import com.myFullstackIbrahim.employee_managment.abstracts.EmployeeService;
import com.myFullstackIbrahim.employee_managment.dtos.EmployeeCreate;
import com.myFullstackIbrahim.employee_managment.dtos.EmployeeUpdate;
import com.myFullstackIbrahim.employee_managment.entities.Departement;
import com.myFullstackIbrahim.employee_managment.entities.Employee;
import com.myFullstackIbrahim.employee_managment.repositories.DepartementRepo;
import com.myFullstackIbrahim.employee_managment.repositories.EmployeeRepo;
import com.myFullstackIbrahim.employee_managment.shared.CustomResponseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    // OLD VERSION:
    /*
    List<Employee> employees = new ArrayList<Employee>(
            List.of(
                    new Employee(
                            UUID.randomUUID(),
                            "john",
                            "doe",
                            "john.doe@exemple.com",
                            "+12345454545",
                            LocalDate.of(2024, 2, 23),
                            "software eng",
                            UUID.fromString("550e8400-e29b-41d4-a716-446655440000")
                    ),
                    new Employee(
                            UUID.randomUUID(),
                            "John",
                            "Row",
                            "john.row@example.com",
                            "+123356789",
                            LocalDate.now(),
                            "Software Engineer",
                            UUID.randomUUID()
                    )
            )
    );
    */

    List<Employee> employees = new ArrayList<Employee>();

    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private DepartementRepo departementRepo;

//    no need to injection because you already inject it in the @PreAuthorize
//    @Autowired
//    private SecurityUtils securityUtils;


    @Override
    //@PreAuthorize("@securityUtils.isOwner(#employeeId)")
    public Employee findOne(UUID employeeId) {

        // OLD VERSION:
        /*
        Optional<Employee> employee = employees.stream().filter(emp -> emp.getId().equals(employeeId)).findFirst();
        if (employee.isEmpty()) {
            throw CustomResponseException.ResourceNotFound("Employee with id " + employeeId + " not found");
        }
        return employee.get();
        */

        return employeeRepo.findById(employeeId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("Employee not found with id: " + employeeId));

    }

    public List<Employee> findAll() {

        // OLD VERSION:
        /*
        employees = employeeRepo.findAll();
        return employeeRepo.findAll();
        */

        return employees = employeeRepo.findAll();
    }

    public Employee createOne(EmployeeCreate employeeCreateDTO) {

        // SAME IN OLD VERSION (kept here for reference)
        /*
        Employee employee = new Employee();
        employee.setDepartmentId(UUID.randomUUID());
        employee.setFirstName(employeeCreateDTO.firstName());
        employee.setLastName(employeeCreateDTO.lastName());
        employee.setEmail(employeeCreateDTO.email());
        employee.setPosition(employeeCreateDTO.position());
        employee.setPhoneNumber(employeeCreateDTO.phoneNumber());
        employee.setHireDate(employeeCreateDTO.hireDate());
        employeeRepo.save(employee);
        return employee;
        */

        Employee employee = new Employee();
        System.out.println("employeeCreateDTO.departement()");
        System.out.println(employeeCreateDTO.departement());
        Departement departement = departementRepo.findById(employeeCreateDTO.departement())
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("dpartement with id" + employeeCreateDTO.departement() + " not found"));
        System.out.println(departement);
        employee.setDepartmentId(departement);
        employee.setFirstName(employeeCreateDTO.firstName());
        employee.setLastName(employeeCreateDTO.lastName());
        employee.setEmail(employeeCreateDTO.email());
        employee.setPosition(employeeCreateDTO.position());
        employee.setPhoneNumber(employeeCreateDTO.phoneNumber());
        employee.setHireDate(employeeCreateDTO.hireDate());
        employee.setDepartmentId(departement);
        employeeRepo.save(employee);
        return employee;
    }

    public void deleteEmployee(UUID employeeId) {

        // OLD VERSION:
        /*
        Optional<Employee> employee = employees.stream()
                .filter(emp -> emp.getId().equals(employeeId))
                .findFirst();
        employee.ifPresent( value -> employeeRepo.deleteById(value.getId()) );
        */

        Optional<Employee> employee = employeeRepo.findById(employeeId);
        //if the employee is present it will be deleted
        employee.ifPresent(value -> employeeRepo.deleteById(value.getId()));
    }

    @Override
//    @PreAuthorize("@securityUtils.isOwner(#employeeId)")
    public Employee updateEmployee(UUID employeeId, EmployeeUpdate employee) {

        // OLD VERSION:
        /*
        Employee employeeOptinal = employees.stream()
                .filter(emp -> emp.getId().equals(employeeId))
                .findFirst()
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("Employee with id " + employeeId + " not found"));
        employeeOptinal.setFirstName(employee.firstName());
        employeeOptinal.setLastName(employee.lastName());
        employeeOptinal.setPhoneNumber(employee.phoneNumber());
        employeeOptinal.setPosition(employee.position());
        return employeeOptinal;
        */

        Employee employeeOptinal = employeeRepo.findById(employeeId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("Employee with id " + employeeId + " not found"));
        employeeOptinal.setFirstName(employee.firstName());
        employeeOptinal.setLastName(employee.lastName());
        employeeOptinal.setPhoneNumber(employee.phoneNumber());
        employeeOptinal.setPosition(employee.position());
        employeeRepo.save(employeeOptinal);
        return employeeOptinal;
    }
}