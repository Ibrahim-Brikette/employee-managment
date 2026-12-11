package com.myFullstackIbrahim.employee_managment.dtos;

import jakarta.validation.constraints.NotNull;

public record ResetPasword(
        @NotNull(message = "User Name is required  !!!")
        String username
) {
}
