package com.myFullstackIbrahim.employee_managment.services;

import com.myFullstackIbrahim.employee_managment.abstracts.DepartementService;
import com.myFullstackIbrahim.employee_managment.dtos.DepartementCreate;
import com.myFullstackIbrahim.employee_managment.dtos.PaginatedResponse;
import com.myFullstackIbrahim.employee_managment.entities.Departement;
import com.myFullstackIbrahim.employee_managment.repositories.DepartementRepo;
import com.myFullstackIbrahim.employee_managment.shared.CustomResponseException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DepaartementServiceImpl implements DepartementService {
    @Autowired
    DepartementRepo departementRepo;

    @Override
    public PaginatedResponse<Departement> findAll(int page, int size, HttpServletRequest request) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Departement> departements = departementRepo.findAll(pageable);
        String basedUrl = request.getRequestURL().toString();
        return new PaginatedResponse(
                departements.getContent(),
                departements.getNumber(),
                departements.getTotalPages(),
                departements.getTotalElements(),
                departements.hasNext(),
                departements.hasPrevious(),
                departements.hasNext() ? String.format("%s?page=%d&size=%d", basedUrl, page + 2, size) : null,
                departements.hasPrevious() ? String.format("%s?page=%d&size=%d", basedUrl, page - 2, size) : null

        );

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
