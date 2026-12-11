package com.myFullstackIbrahim.employee_managment;

import com.myFullstackIbrahim.employee_managment.dtos.LoginRequest;
import com.myFullstackIbrahim.employee_managment.entities.Departement;
import com.myFullstackIbrahim.employee_managment.entities.Employee;
import com.myFullstackIbrahim.employee_managment.entities.UserAccount;
import com.myFullstackIbrahim.employee_managment.repositories.DepartementRepo;
import com.myFullstackIbrahim.employee_managment.repositories.EmployeeRepo;
import com.myFullstackIbrahim.employee_managment.repositories.UserAccountRepo;
import com.myFullstackIbrahim.employee_managment.services.AuthService;
import com.myFullstackIbrahim.employee_managment.services.EmailService;
import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.testcontainers.containers.PostgreSQLContainer;

import java.time.LocalDate;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasSize;

//C:\Windows\System32>docker pull postgres:17.7
//docker run --rm -e POSTGRES_PASSWORD=test postgres:17.7
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class EmployeeIntegrationTest {
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17.7");

    @LocalServerPort
    private Integer port;

    @MockitoBean
    private EmailService emailService;

    @Autowired
    private DepartementRepo departementRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserAccountRepo userAccountRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private Departement departement;
    private Employee employeeAdmin;
    private UserAccount userAdminAccount;
    private UserAccount userAccount;
    private String adminToken;
    private String userToken;

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
//        registry.add("spring.datasource.url", new Supplier<String>() {
//            @Override
//            public String get() {
//                return postgres.getJdbcUrl();
//            }
//        });
        //from the docker instance
        registry.add("spring.datasource.url", postgres::getJdbcUrl);

        registry.add("spring.datasource.username", postgres::getUsername);

        registry.add("spring.datasource.password", postgres::getPassword);


    }

    @BeforeAll
    static void beforeAll() {
        postgres.start();
    }

    @AfterAll
    static void afterAll() {
        postgres.stop();
    }

    private Employee createEmployee() {
        return new Employee(
                null,
                "Ibrahim",
                "Ben Ali",
                "ibrahim.benali@example.com",
                "+21612345678",
                LocalDate.of(2026, 6, 22),
                "Software Engineer",
                false,
                "some-token",
                departement
        );

    }

    private Employee createEmployee(String firstName, String lastName, String email, String phone, Departement departement) {
        Employee employee = new Employee();
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setEmail(email);
        employee.setPhoneNumber(phone);
        employee.setHireDate(LocalDate.now());
        employee.setPosition("Developer");
        employee.setVerified(true);
        employee.setDepartmentId(departement);
        return employee;
    }

    private Departement createDepartement(String name) {
        Departement departement = new Departement();
        departement.setName(name);
        return departement;
    }

    private UserAccount createUserAccount(Employee employee, String username, String password) {
        UserAccount user = new UserAccount();
        user.setEmployee(employee);
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");
        return user;

    }

    // it is the signup equivalent
    private UserAccount createUserAccount(Employee employee, String username, String password, String role) {
        UserAccount user = new UserAccount();
        user.setEmployee(employee);
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        return user;

    }

    //comunicating with thes server
    private String getToken(UserAccount user) {
        LoginRequest loginRequest = new LoginRequest(user.getUsername(), "12345678");
        return given()
                .contentType("application/json")
                .body(loginRequest)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(201)
                .extract()
                .jsonPath()
                //the data is an attribute in global response
                .getString("data");
    }

    @BeforeEach
    void beforeEach() {
        RestAssured.baseURI = "http://localhost:" + port;
        //best practice
        userAccountRepo.deleteAll();
        employeeRepo.deleteAll();
        departementRepo.deleteAll();
        departement = new Departement(null, "IT");
        Departement dep1 = createDepartement("iot");
        Departement dep2 = createDepartement("finance");
        Departement dep3 = createDepartement("rh");
        departementRepo.saveAll(List.of(departement, dep1, dep2, dep3));
        employeeAdmin = createEmployee();
        Employee emp1 = createEmployee("Smith", "DSA", "smith@gmail.com", "+21612345671", dep1);
        Employee emp2 = createEmployee("Sky", "ASD", "sky@gmail.com", "+21612345672", dep2);
        Employee emp3 = createEmployee("Jessie", "WER", "jessie@gmail.com", "+21612345673", dep3);
        employeeRepo.saveAll(List.of(employeeAdmin, emp1, emp2, emp3));
        userAdminAccount = createUserAccount(employeeAdmin, employeeAdmin.getFirstName() + " " + employeeAdmin.getLastName(), "12345678", "ADMIN");
        userAccount = createUserAccount(emp1, emp1.getFirstName() + " " + emp1.getLastName(), "12345678");
        userAccountRepo.save(userAdminAccount);
        userAccountRepo.save(userAccount);
        adminToken = getToken(userAdminAccount);
        userToken = getToken(userAccount);
        System.out.println("Token: " + adminToken);
        System.out.println("user Token: " + userToken);
    }

    @Test
    void shouldGetAllEmployeesAsAdmin() {
        given().header("Authorization", "Bearer " + adminToken)
                .when()
//                /employees?page=1&size=2
                .get("/employees?page=1&size=4")
                .then()
                .statusCode(200)
//                .extract()

                //the data is an attribute in global response
                .body("data.content", hasSize(4));
//                .body("data.content[0].firstName", equalTo("Ibrahim"));
//                .body("data.content[0].firstName", notNullValue());


    }

    @Test
    void shouldNotGetAllEmployeesAsUser() {
        given().header("Authorization", "Bearer " + userToken)
                .when()
//                /employees?page=1&size=2
                .get("/employees?page=1&size=4")
                .then()
                .statusCode(403);
//                .body("data.content[0].firstName", equalTo("Ibrahim"));
//                .body("data.content[0].firstName", notNullValue());


    }

    // because the default page size is 3 and i ask for 4
//    Actual: <[{id=6749e986-eac1-4a68-a563-9563227f959d, firstName=Ibrahim, lastName=Ben Ali, email=ibrahim.benali@example.com, phoneNumber=+21612345678, hireDate=2026-06-22, position=Software Engineer, token=some-token, departement_id=807eddbf-1ca5-4ceb-b39f-0edc686337c9, verified=false},
//    {id=f7d939ee-c916-4606-ad7a-a9dc1d15c449, firstName=Smith, lastName=DSA, email=smith@gmail.com, phoneNumber=+21612345671, hireDate=2026-06-23, position=Developer, token=null, departement_id=18e39b15-3845-4b61-a5f0-cfdac9547588, verified=true},
//    {id=11d78949-c27c-4684-9f92-0aa57dca44bb, firstName=Sky, lastName=ASD, email=sky@gmail.com, phoneNumber=+21612345672, hireDate=2026-06-23, position=Developer, token=null, departement_id=54fbe5e8-160f-4490-a0d7-cb7955b647fa, verified=true}]>

}
