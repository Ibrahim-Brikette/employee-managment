package com.myFullstackIbrahim.employee_managment.dtos;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public record LeaveRequestUpdate(
        @NotNull(message = "end_date")
        @FutureOrPresent
        Date endDate,
        @NotNull(message = "the status shouldn't be null")
        String status
) {
}
