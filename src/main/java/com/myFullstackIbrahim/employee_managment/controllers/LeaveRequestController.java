package com.myFullstackIbrahim.employee_managment.controllers;

import com.myFullstackIbrahim.employee_managment.entities.LeaveRequest;
import com.myFullstackIbrahim.employee_managment.services.LeaveRequestServiceImpl;
import com.myFullstackIbrahim.employee_managment.shared.GlobalResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/leaverequests")
public class LeaveRequestController {

    @Autowired
    LeaveRequestServiceImpl leaveRequestService;

    @GetMapping("/")
    public ResponseEntity<GlobalResponse<List<LeaveRequest>>> findAll() {
        return new ResponseEntity<>(new GlobalResponse<>(leaveRequestService.findAll()), HttpStatus.OK);
    }

    @GetMapping("/{leaverequestId}")
    public ResponseEntity<GlobalResponse<LeaveRequest>> findOne(@PathVariable UUID leaverequestId) {
        return new ResponseEntity<>(new GlobalResponse<>(leaveRequestService.findOne(leaverequestId)), HttpStatus.OK);
    }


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
