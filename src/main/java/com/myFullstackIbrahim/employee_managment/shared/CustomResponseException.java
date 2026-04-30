package com.myFullstackIbrahim.employee_managment.shared;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CustomResponseException extends RuntimeException {
    private int code;
    private String message;

    public static CustomResponseException ResourceNotFound(String message) {
        return new CustomResponseException(404, message);
    }

    public static CustomResponseException BadRequest(String message) {
        return new CustomResponseException(400, message);
    }

    public static CustomResponseException BadCredentials(String message) {
        return new CustomResponseException(401, message);
    }

    public static CustomResponseException Forbidden(String message) {
        return new CustomResponseException(403, message);
    }
}
