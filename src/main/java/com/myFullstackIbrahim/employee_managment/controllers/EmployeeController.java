package com.myFullstackIbrahim.employee_managment.controllers;

import com.myFullstackIbrahim.employee_managment.abstracts.EmployeeService;
import com.myFullstackIbrahim.employee_managment.abstracts.LeaveRequestService;
import com.myFullstackIbrahim.employee_managment.dtos.*;
import com.myFullstackIbrahim.employee_managment.entities.Employee;
import com.myFullstackIbrahim.employee_managment.entities.LeaveRequest;
import com.myFullstackIbrahim.employee_managment.shared.GlobalResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
//is the source of your endpoints

@RequestMapping("/employees")
@Tag(name = "Employees", description = "Employees and their leave requests")
public class EmployeeController {
    //1. Shorter and cleaner initialization
    private final EmployeeService employeeService;
    /*
    field injection
    @Autowired
    private EmployeeService employeeService;
    * */
    @Autowired
    LeaveRequestService leaveRequestService;


    /// / repo directecly autowired in  a controller is a menace
//    @Autowired
//    LeaveRequestRepo leaveRequestRepo;
//

    //constructor injection
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;

    }

    @Operation(summary = "List employees (paginated)", description = "page is 1-based.")
    @GetMapping
    public ResponseEntity<GlobalResponse<PaginatedResponse<Employee>>> findAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "3") int size,
            HttpServletRequest request
    ) {
        int zeroBased = page - 1;
        Page<Employee> employees = employeeService.findAll(zeroBased, size);
        String basedUrl = request.getRequestURL().toString();
        String nextPageUrl = employees.hasNext() ? String.format("%s?page=%d&size=%d", basedUrl, zeroBased + 1, size) : null;
        String previousPageUrl = employees.hasPrevious() ? String.format("%s?page=%d&size=%d", basedUrl, zeroBased - 1, size) : null;
        PaginatedResponse paginatedResponse = new PaginatedResponse(
                employees.getContent(),
                employees.getNumber(),
                employees.getTotalPages(),
                employees.getTotalElements(),
                employees.hasNext(),
                employees.hasPrevious(),
                nextPageUrl,
                previousPageUrl
        );
        return new ResponseEntity<>(new GlobalResponse<>(paginatedResponse), HttpStatus.OK);
    }

    //    @GetMapping("/{employeeId}")
//    public ResponseEntity<Employee> findOne(@PathVariable UUID employeeId) {
//        Optional<Employee> employee = employees.stream() |
//    .filter(emp -> emp.getId().equals(employeeId))
//                .findFirst();
//
//        if (employee isEmpty()){
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//
//            I
//        }
//        return new ResponseEntity<Employee>(employee.get(), HttpStatus.OK);
//    }

    //No storage. A stream is not a data structure that stores elements; instead,
    // it conveys elements from a source such as a data structure, an array, a generator function, or an I/O channel,
    // through a pipeline of computational operations.
    //Intermediate operations return a new stream.
    // They are always lazy; executing an intermediate operation such as filter() does not actually perform any filtering,
    // but instead creates a new stream that, when traversed, contains the elements of the initial stream that match the given predicate.
    // Traversal of the pipeline source does not begin until the terminal operation of the pipeline is executed.
    //Terminal operations, such as Stream.forEach or IntStream.sum, may traverse the stream to produce a result or a side-effect.
    // After the terminal operation is performed, the stream pipeline is considered consumed,
    // and can no longer be used; if you need to traverse the same data source again, you must return to the data source to get a new stream. In almost all cases, terminal operations are eager, completing their traversal of the data source and processing of the pipeline before returning. Only the terminal operations iterator() and spliterator() are not; these are provided as an "escape hatch" to enable arbitrary client-controlled pipeline traversals in the event that the existing operations are not sufficient to the task.
    @Operation(summary = "Get one employee")
    @GetMapping("/{employeeId}")
    public ResponseEntity<GlobalResponse<Employee>> findOne(@PathVariable UUID employeeId) {
        return new ResponseEntity<>(new GlobalResponse<>(employeeService.findOne(employeeId)), HttpStatus.OK);
    }

    //The first service provider or empty Optional if no service providers are located
    @Operation(summary = "Create an employee")
    @PostMapping
    public ResponseEntity<GlobalResponse<Employee>> createOne(@RequestBody @Valid EmployeeCreate employee) {
//        employee.setId(UUID.randomUUID());
//        employee.setDepartmentId(UUID.randomUUID());
//        employees.add(employee);

        return new ResponseEntity<>(new GlobalResponse<>(employeeService.createOne(employee)), HttpStatus.CREATED);


    }

    @Operation(summary = "Delete an employee", description = "ADMIN only.")
    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable UUID employeeId) {
//        if (!employees.stream().filter(emp -> emp.getId().equals(employeeId)).findFirst().isPresent()) {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
        employeeService.deleteEmployee(employeeId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

    @Operation(summary = "Update an employee")
    @PutMapping("/{employeeId}")
    public ResponseEntity<GlobalResponse<Employee>> updateEmployee(@PathVariable UUID employeeId, @RequestBody @Valid EmployeeUpdate employee) {
//        Employee employeeOptinal = employees.stream().filter(emp -> emp.getId().equals(employeeId)).findFirst().orElseThrow(() -> CustomResponseException.ResourceNotFound("Employee with id " + employeeId + " not found"));
//
//        employeeOptinal.setFirstName(employee.getFirstName());
//        employeeOptinal.setLastName(employee.getLastName());
//        employeeOptinal.setDepartmentId(employee.getDepartmentId());
//        employeeOptinal.setEmail(employee.getEmail());
//        employeeOptinal.setPhoneNumber(employee.getPhoneNumber());
//        employeeOptinal.setPosition(employee.getPosition());
        return new ResponseEntity<>(new GlobalResponse<>(employeeService.updateEmployee(employeeId, employee)), HttpStatus.ACCEPTED);

    }


    @Operation(summary = "Create a leave request for an employee")
    @PostMapping("/{employeeId}/leave-request")
    public ResponseEntity<GlobalResponse<LeaveRequest>> createLeaveRequest
            (@RequestBody @Valid LeaveRequestCreate leaveRequest, @PathVariable UUID employeeId) {
        Employee employee = employeeService.findOne(employeeId);
        return new ResponseEntity<>(new GlobalResponse<>(leaveRequestService.createOne(leaveRequest, employee.getId())), HttpStatus.OK);
    }

    @Operation(summary = "Update an employee's leave request")
    @PutMapping("/{employeeId}/leave-request/{leaveId}")
    public ResponseEntity<GlobalResponse<LeaveRequest>> updateLeaveRequest(@RequestBody @Valid LeaveRequestUpdate leaveRequest, @PathVariable UUID employeeId, @PathVariable UUID leaveId) {
        return new ResponseEntity<>(new GlobalResponse<>(leaveRequestService.updateOne(employeeId, leaveId, leaveRequest)), HttpStatus.OK);
    }

    @Operation(summary = "List an employee's leave requests")
    @GetMapping("/{employeeId}/leave-requests")
    public ResponseEntity<GlobalResponse<List<LeaveRequest>>> findAllLeaveRequest(@PathVariable UUID employeeId) {
        return new ResponseEntity<>(new GlobalResponse<>(leaveRequestService.findAllByEmployeeId(employeeId)), HttpStatus.OK);
    }

    @Operation(summary = "Get one leave request of an employee")
    @GetMapping("/{employeeId}/leave-requests/{leaveId}")
    public ResponseEntity<GlobalResponse<LeaveRequest>> findALeaveRequest(@PathVariable UUID employeeId, @PathVariable UUID leaveId) {
        LeaveRequest leaveRequest = leaveRequestService.findALeaveRequest(employeeId, leaveId);
        return new ResponseEntity<>(new GlobalResponse<>(leaveRequest), HttpStatus.OK);
    }


}
