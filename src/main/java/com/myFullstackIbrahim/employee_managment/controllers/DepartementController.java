package com.myFullstackIbrahim.employee_managment.controllers;

import com.myFullstackIbrahim.employee_managment.abstracts.DepartementService;
import com.myFullstackIbrahim.employee_managment.dtos.DepartementCreate;
import com.myFullstackIbrahim.employee_managment.dtos.PaginatedResponse;
import com.myFullstackIbrahim.employee_managment.entities.Departement;
import com.myFullstackIbrahim.employee_managment.shared.GlobalResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/departements")
@Tag(name = "Departments")
public class DepartementController {
    @Autowired
    DepartementService departementService;

    @Operation(summary = "List departments (paginated)", description = "page is 1-based.")
    @GetMapping
    public ResponseEntity<GlobalResponse<PaginatedResponse<Departement>>> findAll(@RequestParam(defaultValue = "1") int page,
                                                                                  @RequestParam(defaultValue = "3") int size,
                                                                                  HttpServletRequest request
    ) {
        int zeroBased = page - 1;
        return new ResponseEntity<>(new GlobalResponse<>(departementService.findAll(zeroBased, size, request)), HttpStatus.OK);
    }

    @Operation(summary = "Get one department")
    @GetMapping("/{depId}")
    public ResponseEntity<GlobalResponse<Departement>> findOne(@PathVariable UUID depId) {
        return new ResponseEntity<>(new GlobalResponse<>(departementService.findOne(depId)), HttpStatus.OK);
    }

    @Operation(summary = "Create a department")
    @PostMapping
    public ResponseEntity<GlobalResponse<Departement>> createOne(@RequestBody @Valid DepartementCreate departement) {
        return new ResponseEntity<>(new GlobalResponse<>(departementService.createOne(departement)), HttpStatus.OK);
    }

    @Operation(summary = "Delete a department")
    @DeleteMapping("/{depId}")
    public ResponseEntity<GlobalResponse<Void>> deleteOne(@PathVariable UUID depId) {
        departementService.deleteOne(depId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Operation(summary = "Update a department")
    @PutMapping("/{depId}")
    public ResponseEntity<GlobalResponse<Departement>> updateOne(@PathVariable UUID depId, @RequestBody @Valid DepartementCreate departement) {

        return new ResponseEntity<>(new GlobalResponse<>(departementService.updateOne(depId, departement)), HttpStatus.OK);
    }
}
