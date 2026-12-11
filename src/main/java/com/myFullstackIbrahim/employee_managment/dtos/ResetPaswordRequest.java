package com.myFullstackIbrahim.employee_managment.dtos;

public record ResetPaswordRequest(
        String token,
        String password
) {
}
