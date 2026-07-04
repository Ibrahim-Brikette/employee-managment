package com.myFullstackIbrahim.employee_managment.abstracts;

import com.myFullstackIbrahim.employee_managment.dtos.DepartementCreate;
import com.myFullstackIbrahim.employee_managment.dtos.PaginatedResponse;
import com.myFullstackIbrahim.employee_managment.entities.Departement;
import jakarta.servlet.http.HttpServletRequest;

import java.util.UUID;

public interface DepartementService {
    PaginatedResponse<Departement> findAll(int page, int size, HttpServletRequest request);

    Departement createOne(DepartementCreate dep);

    Departement findOne(UUID depId);

    void deleteOne(UUID depId);

    Departement updateOne(UUID depId, DepartementCreate dep);


}
