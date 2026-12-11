package com.myFullstackIbrahim.employee_managment;

import com.myFullstackIbrahim.employee_managment.dtos.EmployeeCreate;
import com.myFullstackIbrahim.employee_managment.entities.Departement;
import com.myFullstackIbrahim.employee_managment.entities.Employee;
import com.myFullstackIbrahim.employee_managment.repositories.DepartementRepo;
import com.myFullstackIbrahim.employee_managment.repositories.EmployeeRepo;
import com.myFullstackIbrahim.employee_managment.services.EmailService;
import com.myFullstackIbrahim.employee_managment.services.EmployeeServiceImpl;
import com.myFullstackIbrahim.employee_managment.shared.CustomResponseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @Mock
    private EmployeeRepo employeeRepo;

    @Mock
    private DepartementRepo departementRepo;

    @Mock
    private EmailService emailService;
    @InjectMocks
    private EmployeeServiceImpl employeeService;


    private Departement testDepartment;
    private UUID departmentId;
    private EmployeeCreate employeeCreate;

    @BeforeEach
    void setUp() {
        departmentId = UUID.randomUUID();
        testDepartment = new Departement(departmentId, "IT");
        employeeCreate = new EmployeeCreate(
                "John",
                "Doe",
                "john@example.com",
                "1234567890",
                LocalDate.now(),
                "Developer",
                departmentId
        );
    }

    @Test
    @DisplayName("createOne should create employee successfully")
    void createOne_shouldCreateEmployeeSuccessfully() {
        // ARRANGE
        when(departementRepo.findById(departmentId))
                .thenReturn(Optional.of(testDepartment));

        when(employeeRepo.save(any(Employee.class)))
                .thenAnswer(i -> i.getArgument(0));

        doNothing().when(emailService)
                .sendAccountCreationEmail(
                        any(String.class), any(String.class));

        // ACT
        Employee result = employeeService.createOne(employeeCreate);

        // ASSERT
        assertEquals("John", result.getFirstName());

        // Verify
        verify(emailService, times(1))
                .sendAccountCreationEmail(eq("john@example.com"), any(String.class));
    }

    @Test
    @DisplayName("createOne should throw exception when department not found")
    void createOne_shouldThrowExceptionWhenDepNotFound() {
        when(departementRepo.findById(departmentId)).thenReturn(Optional.empty());

        CustomResponseException exception = assertThrows(
                CustomResponseException.class,
                () -> employeeService.createOne(employeeCreate)
        );

        assertTrue(exception.getMessage().contains("dpeartement with id" + departmentId + " not found"));

        verify(emailService, never())
                .sendAccountCreationEmail(any(String.class), any(String.class));
        verify(employeeRepo, never())
                .save(any(Employee.class));
    }
}
