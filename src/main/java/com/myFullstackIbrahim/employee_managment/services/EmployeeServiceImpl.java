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
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.mail.MailException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    EmailService emailService;
    @Autowired
    private EmployeeRepo employeeRepo;


    //    no need to injection because you already inject it in the @PreAuthorize
//    @Autowired
//    private SecurityUtils securityUtils;
    @Autowired
    private DepartementRepo departementRepo;

    @Override
    @PreAuthorize("hasRole('ADMIN') or @securityUtils.isOwner(#employeeId)")
    public Employee findOne(UUID employeeId) {

        // OLD VERSION:
        /*
        Optional<Employee> employee = employees.stream().filter(emp -> emp.getId().equals(employeeId)).findFirst();
        if (employee.isEmpty()) {
            throw CustomResponseException.ResourceNotFound("Employee with id " + employeeId + " not found");
        }
        return employee.get();
        */
        System.out.println(employeeId);
        return employeeRepo.findById(employeeId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("Employee not found with id: " + employeeId));

    }

    @PreAuthorize("hasRole('ADMIN')")
    public Page<Employee> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        //build in JPa
        // OLD VERSION:
        /*
        employees = employeeRepo.findAll();
        return employeeRepo.findAll();
        */

        return employeeRepo.findAll(pageable);
    }

    @Transactional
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
        Departement departement = departementRepo.findById(employeeCreateDTO.departement())
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("departement with id" + employeeCreateDTO.departement() + " not found"));

        String token = UUID.randomUUID().toString();
        employee.setVerified(false);
        employee.setToken(token);

        employee.setDepartmentId(departement);
        employee.setFirstName(employeeCreateDTO.firstName());
        employee.setLastName(employeeCreateDTO.lastName());
        employee.setEmail(employeeCreateDTO.email());
        employee.setPosition(employeeCreateDTO.position());
        employee.setPhoneNumber(employeeCreateDTO.phoneNumber());
        employee.setHireDate(employeeCreateDTO.hireDate());
        employee.setDepartmentId(departement);
        try {

            employeeRepo.save(employee);
            emailService.sendAccountCreationEmail(employee.getEmail(), token);
        } catch (DataIntegrityViolationException e) {

            throw CustomResponseException.BadRequest(
                    "Employee email already exists");

        } catch (MailException e) {

            throw CustomResponseException.InternalServerError(
                    "Employee created but email sending failed");

        }

        return employee;
    }

    @PreAuthorize("hasRole('ADMIN')")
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
    @PreAuthorize("hasRole('ADMIN') or @securityUtils.isOwner(#employeeId)")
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
        if (employee.departement() != null) {
            Departement departement = departementRepo.findById(employee.departement())
                    .orElseThrow(() -> CustomResponseException.ResourceNotFound("Department not found with id: " + employee.departement()));
            employeeOptinal.setDepartmentId(departement);
        }
        employeeRepo.save(employeeOptinal);
        return employeeOptinal;
    }
}
//
//5. Same function WITHOUT @Transactional
//
//Now you must manually manage rollback.
//
//public Employee createOne(EmployeeCreate dto) {
//
//    Departement dep = departementRepo.findById(dto.departement())
//            .orElseThrow(() ->
//                    CustomResponseException.ResourceNotFound(
//                            "Department not found"));
//
//    Employee employee = new Employee();
//
//    employee.setVerified(false);
//    employee.setToken(UUID.randomUUID().toString());
//
//    employee.setDepartmentId(dep);
//    employee.setFirstName(dto.firstName());
//    employee.setLastName(dto.lastName());
//    employee.setEmail(dto.email());
//    employee.setPosition(dto.position());
//    employee.setPhoneNumber(dto.phoneNumber());
//    employee.setHireDate(dto.hireDate());
//
//    try {
//
//        employee = employeeRepo.save(employee);
//
//        emailService.sendAccountCreationEmail(
//                employee.getEmail(),
//                employee.getToken());
//
//        return employee;
//
//    } catch (MailException e) {
//
//        // manual compensation
//        employeeRepo.delete(employee);
//
//        throw CustomResponseException.InternalServerError(
//                "Account creation email could not be sent");
//    }
//}
//Drawbacks
//
//Without @Transactional:
//
//You must manually undo operations.
//If deletion fails, database becomes inconsistent.
//More code.
//Error-prone.