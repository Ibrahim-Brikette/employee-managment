package com.myFullstackIbrahim.employee_managment.controllers;

import com.myFullstackIbrahim.employee_managment.dtos.PaginatedResponse;
import com.myFullstackIbrahim.employee_managment.entities.LeaveRequest;
import com.myFullstackIbrahim.employee_managment.services.LeaveRequestServiceImpl;
import com.myFullstackIbrahim.employee_managment.shared.GlobalResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/leaverequests")
@Tag(name = "Leave requests", description = "All leave requests across employees")
public class LeaveRequestController {

    @Autowired
    LeaveRequestServiceImpl leaveRequestService;

    @Operation(summary = "List all leave requests (paginated)", description = "page is 1-based.")
    @GetMapping
    public ResponseEntity<GlobalResponse<PaginatedResponse<LeaveRequest>>> findAll(@RequestParam(defaultValue = "1") int page,
                                                                                   @RequestParam(defaultValue = "2") int size,
                                                                                   HttpServletRequest request) {

        return new ResponseEntity<>(new GlobalResponse<>(leaveRequestService.findAll(page, size, request)), HttpStatus.OK);
    }

    @Operation(summary = "Get one leave request")
    @GetMapping("/{leaverequestId}")
    public ResponseEntity<GlobalResponse<LeaveRequest>> findOne(@PathVariable UUID leaverequestId) {
        return new ResponseEntity<>(new GlobalResponse<>(leaveRequestService.findOne(leaverequestId)), HttpStatus.OK);
    }


    @Operation(summary = "Delete a leave request")
    @DeleteMapping("/{leaverequestId}")
    public ResponseEntity<GlobalResponse<Void>> deleteOne(@PathVariable UUID leaverequestId) {
        leaveRequestService.deleteOne(leaverequestId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

//    @PutMapping("/{leaverequestId}")
//    public ResponseEntity<GlobalResponse<LeaveRequest>> updateOne(@PathVariable UUID leaverequestId, @RequestBody @Valid LeaveRequestUpdate leaveRequest) {
//        return new ResponseEntity<>(new GlobalResponse<>(leaveRequestService.updateOne(leaverequestId, leaveRequest)), HttpStatus.OK);
//    }

}
