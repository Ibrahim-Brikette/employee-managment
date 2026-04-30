package com.myFullstackIbrahim.employee_managment.abstracts;

import com.myFullstackIbrahim.employee_managment.dtos.DepartementCreate;
import com.myFullstackIbrahim.employee_managment.entities.Departement;

import java.util.List;
import java.util.UUID;

public interface DepartementService {
    List<Departement> findAll();

    Departement createOne(DepartementCreate dep);

    Departement findOne(UUID depId);

    void deleteOne(UUID depId);

    Departement updateOne(UUID depId, DepartementCreate dep);


}
