package com.myFullstackIbrahim.employee_managment.dtos;

import jakarta.validation.constraints.NotNull;

public record DepartementCreate(
        @NotNull(message = "departenent name shouldn t be null")
        String name
) {
}
