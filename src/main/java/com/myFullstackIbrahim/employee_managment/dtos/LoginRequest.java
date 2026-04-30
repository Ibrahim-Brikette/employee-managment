package com.myFullstackIbrahim.employee_managment.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotNull(message = "User Name is required  !!!")
        String username,
        @NotNull(message = "Password is required  !!!")
        @Size(min = 8, message = "  min size is 8")
        String password
) {
}
