package com.example.Lab7.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Assessment {

    @NotEmpty(message = "ID must not be empty")
    @Size(min = 3, message = "ID must be at least 3 characters")
    private String id;

    @NotEmpty(message = "Employee ID must not be empty")
    private String employeeId;

    @NotEmpty(message = "Course ID must not be empty")
    private String courseId;

    @Min(value = 0, message = "Before score must be at least 0")
    @Max(value = 100, message = "Before score must not exceed 100")
    private int beforeScore;

    @Min(value = 0, message = "After score must be at least 0")
    @Max(value = 100, message = "After score must not more than 100")
    private int afterScore;

    @NotNull(message = "Assessment date must not be null")
    @PastOrPresent(message = "Assessment date must not be in the future")
    private LocalDate assessmentDate;

}
