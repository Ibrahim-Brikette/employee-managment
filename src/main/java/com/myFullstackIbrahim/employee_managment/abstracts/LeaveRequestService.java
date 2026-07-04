package com.myFullstackIbrahim.employee_managment.abstracts;

import com.myFullstackIbrahim.employee_managment.dtos.LeaveRequestCreate;
import com.myFullstackIbrahim.employee_managment.dtos.LeaveRequestUpdate;
import com.myFullstackIbrahim.employee_managment.dtos.PaginatedResponse;
import com.myFullstackIbrahim.employee_managment.entities.LeaveRequest;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.UUID;

public interface LeaveRequestService {
    LeaveRequest findOne(UUID leaverepId);

    LeaveRequest updateOne(UUID employeeId, UUID leaveId, LeaveRequestUpdate leaveRequest);

    LeaveRequest createOne(LeaveRequestCreate leaveRequest, UUID employeeId);

    void deleteOne(UUID leaverepId);

    PaginatedResponse<LeaveRequest> findAll(int page, int size, HttpServletRequest request);

    List<LeaveRequest> findAllByEmployeeId(UUID employeeId);

    LeaveRequest findALeaveRequest(UUID employeeId, UUID leaveId);
}
