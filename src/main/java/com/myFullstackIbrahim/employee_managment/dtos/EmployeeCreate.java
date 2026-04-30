package com.myFullstackIbrahim.employee_managment.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.util.UUID;

public record EmployeeCreate(
        @NotNull(message = "first name shouldn't be null")
        String firstName,
        @NotNull(message = "last name shouldn't be null")
        String lastName,
        @NotNull(message = "email shouldn't be null")
        @Email
        String email,
        @NotNull(message = "phone number shouldn't be null")
        @Pattern(regexp = "^\\+\\d{8,15}$", message = "invalid phone number")
        String phoneNumber,
        @PastOrPresent(message = "invalid hire date")
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate hireDate,
        String position,
        @NotNull(message = "Departement is not defined")
        UUID departement
) {
}
//❌ The real problem
//
//@DateTimeFormat is NOT used for JSON (request body).
//
//It is only used for:
//
//query params (@RequestParam)
//path variables (@PathVariable)
//form data
//
//👉 But you are sending JSON → Spring uses Jackson, not Spring formatter.
//
//So your date is not being parsed → becomes null → DB error
