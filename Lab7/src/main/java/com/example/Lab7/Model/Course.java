package com.example.Lab7.Model;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {


    @NotEmpty(message = "ID must not be empty")
    @Size(min = 3, message = "ID must be at least 3 characters")
    private String id;

    @NotEmpty(message = "Title must not be empty")
    @Size(min = 5, message = "Title must be at least 5 characters")
    private String title;

    @NotEmpty(message = "Skill must not be empty")
    private String skill;

    @NotEmpty(message = "Level must not be empty")
    @Pattern(regexp = "^(beginner|intermediate|advanced)$", message = "Invalid course level")
    private String level;

    @Positive(message = "Duration must be positive")
    private int duration;

    @Min(value = 1, message = "Passing score must be at least 1")
    @Max(value = 100, message = "Passing score must not exceed 100")
    private int passingScore;

}
