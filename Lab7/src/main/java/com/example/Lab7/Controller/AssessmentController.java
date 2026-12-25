package com.example.Lab7.Controller;


import com.example.Lab7.API.ApiResponse;
import com.example.Lab7.Model.Assessment;
import com.example.Lab7.Service.AssessmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/assessment")
@RequiredArgsConstructor
public class AssessmentController {

    private final AssessmentService assessmentService;



    @GetMapping("/get")
    public ResponseEntity<?> getAssessment() {

        ArrayList<Assessment> assessments = assessmentService.getAssessment();

        return ResponseEntity.status(200).body(assessments);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addAssessment(@RequestBody@Valid Assessment assessment, Errors errors) {

        if (errors.hasErrors()) {

            return ResponseEntity.status(400).body(
                    new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        assessmentService.addAssessment(assessment);

        return ResponseEntity.status(200).body(
                new ApiResponse("Assessment added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssessment(@PathVariable String id,@RequestBody @Valid Assessment assessment, Errors errors) {

        if (errors.hasErrors()) {

            return ResponseEntity.status(400).body(
                    new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        if (assessmentService.updateAssessment(id, assessment) == true) {

            return ResponseEntity.status(200).body(
                    new ApiResponse("Assessment updated successfully"));
        }

        return ResponseEntity.status(400).body(
                new ApiResponse("Assessment ID not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAssessment(@PathVariable String id) {

        if (assessmentService.deleteAssessment(id) == true) {

            return ResponseEntity.status(200).body(
                    new ApiResponse("Assessment deleted successfully"));
        }

        return ResponseEntity.status(400).body(
                new ApiResponse("Assessment ID not found"));
    }


 // extra end point


    @GetMapping("/get-by-employee-id/{employeeId}")
    public ResponseEntity<?> getByEmployeeId(@PathVariable String employeeId) {

        ArrayList<Assessment> assessments = assessmentService.getByEmployeeId(employeeId);

        return ResponseEntity.status(200).body(assessments);
    }



    @GetMapping("/measure-learning-impact/{id}")
    public ResponseEntity<?> measureLearningImpact(@PathVariable String id) {

        Integer impact = assessmentService.measureLearningImpact(id);

        if (impact == null) {

            return ResponseEntity.status(400).body(new ApiResponse("Assessment ID not found"));
        }

        return ResponseEntity.status(200).body(impact);
    }



    @GetMapping("/get-course-effectiveness/{courseId}")
    public ResponseEntity<?> getCourseEffectiveness(@PathVariable String courseId) {

        Double effectiveness = assessmentService.getCourseEffectiveness(courseId);

        if (effectiveness == null) {

            return ResponseEntity.status(400).body(new ApiResponse("No assessments found for this course"));
        }

        return ResponseEntity.status(200).body(effectiveness);
    }



    @PutMapping("/promote-employee/{employeeId}/{score}")
    public ResponseEntity<?> promoteEmployee(@PathVariable String employeeId,
                                             @PathVariable int score) {

        if (assessmentService.promoteEmployee(employeeId, score) == true) {

            return ResponseEntity.status(200).body(new ApiResponse("Employee promoted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Employee promotion failed"));
    }

}
