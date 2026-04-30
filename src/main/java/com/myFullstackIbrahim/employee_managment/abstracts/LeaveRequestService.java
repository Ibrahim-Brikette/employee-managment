package com.myFullstackIbrahim.employee_managment.abstracts;

import com.myFullstackIbrahim.employee_managment.dtos.LeaveRequestCreate;
import com.myFullstackIbrahim.employee_managment.entities.LeaveRequest;

import java.util.List;
import java.util.UUID;

public interface LeaveRequestService {
    LeaveRequest findOne(UUID leaverepId);

    LeaveRequest createOne(LeaveRequestCreate leaveRequest, UUID employeeId);

    void deleteOne(UUID leaverepId);

    List<LeaveRequest> findAll();

    List<LeaveRequest> findAllByEmployeeId(UUID employeeId);
}
