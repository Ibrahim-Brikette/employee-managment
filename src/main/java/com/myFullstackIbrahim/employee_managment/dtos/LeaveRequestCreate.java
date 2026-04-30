package com.myFullstackIbrahim.employee_managment.dtos;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public record LeaveRequestCreate(
        @FutureOrPresent
        Date startDate,
        @NotNull(message = "end_date")
        @FutureOrPresent
        Date endDate,
        @NotNull(message = "the reason shouldn't be null ")
        String reason

) {
}
