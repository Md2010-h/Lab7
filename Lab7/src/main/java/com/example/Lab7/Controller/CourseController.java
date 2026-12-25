package com.example.Lab7.Controller;


import com.example.Lab7.API.ApiResponse;
import com.example.Lab7.Model.Course;
import com.example.Lab7.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {



    private final CourseService courseService;



    @GetMapping("/get")
    public ResponseEntity<?> getCourse() {

        ArrayList<Course> courses = courseService.getCourse();

        return ResponseEntity.status(200).body(courses);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody@Valid Course course, Errors errors) {

        if (errors.hasErrors()) {

            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        courseService.addCourse(course);

        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable String id, @RequestBody@Valid Course course, Errors errors) {

        if (errors.hasErrors()) {

            return ResponseEntity.status(400).body(
                    new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        if (courseService.updateCourse(id, course) == true) {

            return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Course ID not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id) {

        if (courseService.deleteCourse(id) == true) {

            return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Course ID not found"));
    }


// extra end point


    @GetMapping("/get-by-skill/{skill}")
    public ResponseEntity<?> getBySkill(@PathVariable String skill) {

        ArrayList<Course> courses = courseService.getBySkill(skill);

        return ResponseEntity.status(200).body(courses);
    }



    @GetMapping("/get-by-level/{level}")
    public ResponseEntity<?> getByLevel(@PathVariable String level) {

        ArrayList<Course> courses = courseService.getByLevel(level);

        return ResponseEntity.status(200).body(courses);
    }



    @GetMapping("/get-by-duration/{duration}")
    public ResponseEntity<?> getByDuration(@PathVariable int duration) {

        ArrayList<Course> courses = courseService.getByDuration(duration);

        return ResponseEntity.status(200).body(courses);
    }


    @GetMapping("/recommend-courses/{employeeId}")
    public ResponseEntity<?> recommendCourses(@PathVariable String employeeId) {

        ArrayList<Course> courses = courseService.recommendCourses(employeeId);

        if (courses == null) {

            return ResponseEntity.status(400).body(new ApiResponse("Employee ID not found"));
        }

        return ResponseEntity.status(200).body(courses);
    }

}
