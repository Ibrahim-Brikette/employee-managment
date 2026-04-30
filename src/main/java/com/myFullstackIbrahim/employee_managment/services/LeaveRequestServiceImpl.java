package com.myFullstackIbrahim.employee_managment.services;

import com.myFullstackIbrahim.employee_managment.abstracts.LeaveRequestService;
import com.myFullstackIbrahim.employee_managment.dtos.LeaveRequestCreate;
import com.myFullstackIbrahim.employee_managment.dtos.LeaveRequestUpdate;
import com.myFullstackIbrahim.employee_managment.entities.Employee;
import com.myFullstackIbrahim.employee_managment.entities.LeaveRequest;
import com.myFullstackIbrahim.employee_managment.repositories.EmployeeRepo;
import com.myFullstackIbrahim.employee_managment.repositories.LeaveRequestRepo;
import com.myFullstackIbrahim.employee_managment.shared.CustomResponseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class LeaveRequestServiceImpl implements LeaveRequestService {
    @Autowired
    LeaveRequestRepo leaveRequestRepo;
    @Autowired
    EmployeeRepo employeeRepo;

    @Override
    public LeaveRequest findOne(UUID leaverepId) {
        return leaveRequestRepo.findById(leaverepId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("The repository with id" + leaverepId + " is not found"));
    }

    @Override
    //@PreAuthorize("@securityUtils.isOwner(#employeeId)")
    public LeaveRequest createOne(LeaveRequestCreate leaveRequest, UUID employeeId) {
        LeaveRequest leaveRep = new LeaveRequest();
        leaveRep.setStartDate(leaveRequest.startDate());
        leaveRep.setEndDate(leaveRequest.endDate());
        leaveRep.setReason(leaveRequest.reason());
        leaveRep.setStatus("PENDING");
        leaveRep.setEmployee(employeeRepo.findById(employeeId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("Employee not found with id: " + employeeId)));
        leaveRequestRepo.save(leaveRep);
        return leaveRep;

    }

    @Override
    public void deleteOne(UUID leaverepId) {
        LeaveRequest leaveRequest = leaveRequestRepo.findById(leaverepId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("The repository with id" + leaverepId + " is not found"));
        leaveRequestRepo.deleteById(leaverepId);

    }

    // @PreAuthorize("@securityUtils.isOwner(#employeeId)")
    public LeaveRequest updateOne(UUID employeeId, UUID leaveId, LeaveRequestUpdate leaveRequest) {
        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("The emplyee with id" + employeeId + " is not found"));
        LeaveRequest leaveReq = leaveRequestRepo.findByEmployeeIdAndId(employee.getId(), leaveId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("The emplyee with id" + employeeId + " does not have this request"));

        leaveReq.setEndDate(leaveRequest.endDate());
        leaveReq.setStatus(leaveRequest.status());
        leaveRequestRepo.save(leaveReq);
        return leaveReq;
    }

    @Override
    public List<LeaveRequest> findAll() {
        return new ArrayList<LeaveRequest>(leaveRequestRepo.findAll());
    }

    @Override

    //@PreAuthorize("@securityUtils.isOwner(#employeeId)")
    public List<LeaveRequest> findAllByEmployeeId(UUID employeeId) {
        return leaveRequestRepo.findAllByEmployeeId(employeeId);
    }
}
