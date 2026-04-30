package com.myFullstackIbrahim.employee_managment.controllers;

import com.myFullstackIbrahim.employee_managment.abstracts.DepartementService;
import com.myFullstackIbrahim.employee_managment.dtos.DepartementCreate;
import com.myFullstackIbrahim.employee_managment.entities.Departement;
import com.myFullstackIbrahim.employee_managment.shared.GlobalResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/departements")
public class DepartementController {
    @Autowired
    DepartementService departementService;

    @GetMapping("/")
    public ResponseEntity<GlobalResponse<List<Departement>>> findAll() {
        return new ResponseEntity<>(new GlobalResponse<>(new ArrayList<Departement>(departementService.findAll())), HttpStatus.OK);
    }

    @GetMapping("/{depId}")
    public ResponseEntity<GlobalResponse<Departement>> findOne(@PathVariable UUID depId) {
        return new ResponseEntity<>(new GlobalResponse<>(departementService.findOne(depId)), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<GlobalResponse<Departement>> createOne(@RequestBody @Valid DepartementCreate departement) {
        return new ResponseEntity<>(new GlobalResponse<>(departementService.createOne(departement)), HttpStatus.OK);
    }

    @DeleteMapping("/{depId}")
    public ResponseEntity<GlobalResponse<Void>> deleteOne(@PathVariable UUID depId) {
        departementService.deleteOne(depId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{depId}")
    public ResponseEntity<GlobalResponse<Departement>> updateOne(@PathVariable UUID depId, @RequestBody @Valid DepartementCreate departement) {

        return new ResponseEntity<>(new GlobalResponse<>(departementService.updateOne(depId, departement)), HttpStatus.OK);
    }
}
