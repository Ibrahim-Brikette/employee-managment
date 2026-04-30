package com.myFullstackIbrahim.employee_managment.repositories;

import com.myFullstackIbrahim.employee_managment.entities.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LeaveRequestRepo extends JpaRepository<LeaveRequest, UUID> {
    List<LeaveRequest> findAllByEmployeeId(UUID employeeId);

    Optional<LeaveRequest> findByEmployeeIdAndId(UUID employeeId, UUID id);
//    Optional<LeaveRequest> findByEmployee_IdAndId(UUID employeeId, UUID id);
}
