package com.myFullstackIbrahim.employee_managment;

import com.myFullstackIbrahim.employee_managment.abstracts.EmployeeService;
import com.myFullstackIbrahim.employee_managment.abstracts.LeaveRequestService;
import com.myFullstackIbrahim.employee_managment.config.JwtHelper;
import com.myFullstackIbrahim.employee_managment.controllers.EmployeeController;
import com.myFullstackIbrahim.employee_managment.entities.Departement;
import com.myFullstackIbrahim.employee_managment.entities.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

//request test
@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {
    @Autowired
    private MockMvc mockMvc; //request
    @MockitoBean
    private JwtHelper jwtHelper;
    @MockitoBean
    private EmployeeService employeeService;
    @MockitoBean
    private LeaveRequestService leaveRequestService;
    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    void shouldReturnAllEmployees() throws Exception {
        //Arrange
        Employee employee = new Employee(
                UUID.randomUUID(),
                "Ibrahim",
                "Ben Ali",
                "ibrahim.benali@example.com",
                "+21612345678",
                LocalDate.of(2026, 6, 22),
                "Software Engineer",
                false,
                "some-token",
                new Departement(UUID.randomUUID(), "IT")
        );
        Page<Employee> employeePage = new PageImpl<>(List.of(employee));
        when(employeeService.findAll(0, 3)).thenReturn(employeePage);

        //Assert
        mockMvc.perform(get("/employees")
//                .param("page", "1")
//                .param("size", "3")
                                .with(user("ibrahim").roles("ADMIN"))
                )
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content[0].firstName").value("Ibrahim"));


    }

}
