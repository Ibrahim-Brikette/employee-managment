package com.myFullstackIbrahim.employee_managment.shared;

import lombok.Getter;

import java.util.List;

//getter is needed
@Getter
public class GlobalResponse<T> {
    public final static String SUCCESS = "success";
    public final static String ERROR = "ERROR";
    private final String status;
    private final T data;
    private final List<ErrorItem> errors;

    public GlobalResponse(List<ErrorItem> errors) {
        this.status = ERROR;
        this.data = null;
        this.errors = errors;

    }

    public GlobalResponse(T data) {
        this.status = SUCCESS;
        this.data = data;
        this.errors = null;
    }

    public record ErrorItem(String message) {
    }
}


//status: "success"
//data: [] 1 O
//error: null
//
//
//
//status: "error"
//data: null
//error: [0,0,0]
//
//