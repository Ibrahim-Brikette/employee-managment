package com.myFullstackIbrahim.employee_managment.repositories;

import com.myFullstackIbrahim.employee_managment.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, UUID> {
    //    @Query("SELECT e FROM Employee e WHERE e.accountCreationToken = :token")
    Optional<Employee> findByToken(String token);

}
