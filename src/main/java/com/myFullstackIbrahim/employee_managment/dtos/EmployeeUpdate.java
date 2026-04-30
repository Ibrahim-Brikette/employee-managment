package com.myFullstackIbrahim.employee_managment.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record EmployeeUpdate(@NotNull(message = "first name shouldn't be null")
                             String firstName,
                             @NotNull(message = "last name shouldn't be null")
                             String lastName,
                             @NotNull(message = "email shouldn't be null")
                             @NotNull(message = "phone number shouldn't be null")
                             @Pattern(regexp = "^\\+\\d{8,15}$", message = "invalid phone number")
                             String phoneNumber,
                             String position
) {
}