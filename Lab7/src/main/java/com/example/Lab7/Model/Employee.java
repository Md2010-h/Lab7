package com.example.Lab7.Model;


import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Valid
public class Employee {

    @NotEmpty(message = "ID must not be empty")
    @Size(min = 3, message = "ID must be at least 3 characters")
    private String id;

    @NotEmpty(message = "Name must not be empty")
    @Size(min = 5, message = "Name must be at least 5 characters")
    private String name;

    @NotEmpty(message = "Email must not be empty")
    @Email(message = "Invalid email")
    private String email;

    @NotEmpty(message = "Department must not be empty")
    private String department;

    @NotEmpty(message = "Job title must not be empty")
    private String jobTitle;

    @NotEmpty(message = "Target skill must not be empty")
    private String targetSkill;

    @Min(value = 0, message = "Current level must be at least 0")
    @Max(value = 100, message = "Current level must not exceed 100")
    private int currentLevel;

    @Min(value = 1, message = "Target level must be at least 1")
    @Max(value = 100, message = "Target level must not exceed 100")
    private int targetLevel;

    @NotEmpty(message = "Learning level must not be empty")
    @Pattern(regexp = "^(beginner|intermediate|advanced)$", message = "Invalid learning level")
    private String learningLevel = "beginner";
}
