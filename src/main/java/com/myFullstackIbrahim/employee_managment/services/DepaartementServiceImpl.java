package com.myFullstackIbrahim.employee_managment.services;

import com.myFullstackIbrahim.employee_managment.abstracts.DepartementService;
import com.myFullstackIbrahim.employee_managment.dtos.DepartementCreate;
import com.myFullstackIbrahim.employee_managment.entities.Departement;
import com.myFullstackIbrahim.employee_managment.repositories.DepartementRepo;
import com.myFullstackIbrahim.employee_managment.shared.CustomResponseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DepaartementServiceImpl implements DepartementService {
    @Autowired
    DepartementRepo departementRepo;

    @Override
    public List<Departement> findAll() {
        return departementRepo.findAll();
    }

    @Override
    public Departement createOne(DepartementCreate dep) {
        Departement departement = new Departement();
        departement.setName(dep.name());
        departementRepo.save(departement);
        return departement;

    }/*
    Good — this is a very important Java concept, and your question is exactly the right one.

    🔥 Short answer

    👉 ❌ No, orElseThrow() is NOT available on any type

    👉 ✅ It is a method of Optional<T> only
        ✅ What is Optional<T>?

                👉 A container that may contain:

        a value ✅
        or nothing ❌*/

    @Override
    public Departement findOne(UUID depId) {
        return departementRepo.findById(depId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("dpeartement with id" + depId + " not found"));
    }

    @Override
    public void deleteOne(UUID depId) {
        Departement departement = departementRepo.findById(depId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("dpeartement with id" + depId + " not found"));
        
        departementRepo.deleteById(departement.getId());
    }

    @Override
    public Departement updateOne(UUID depId, DepartementCreate dep) {
        Departement departement = departementRepo.findById(depId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("dpeartement with id" + depId + " not found"));
        ;
        departement.setName(dep.name());
        return departementRepo.save(departement);
    }
}
