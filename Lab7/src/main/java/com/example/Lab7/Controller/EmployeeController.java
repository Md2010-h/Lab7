package com.example.Lab7.Controller;

import com.example.Lab7.API.ApiResponse;
import com.example.Lab7.Model.Employee;
import com.example.Lab7.Service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {


    private final EmployeeService employeeService;



    @GetMapping("/get")
    public ResponseEntity<?> getEmployee() {

        ArrayList<Employee> employees = employeeService.getEmployee();

        return ResponseEntity.status(200).body(employees);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@RequestBody@Valid Employee employee, Errors errors) {

        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        employeeService.addEmployee(employee);

        return ResponseEntity.status(200).body(new ApiResponse("Employee added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable String id, @RequestBody @Valid Employee employee, Errors errors) {

        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(
                    new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        if (employeeService.updateEmployee(id, employee) == true) {

            return ResponseEntity.status(200).body(new ApiResponse("Employee updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Employee ID not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id) {

        if (employeeService.deleteEmployee(id) == true) {

            return ResponseEntity.status(200).body(new ApiResponse("Employee deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Employee ID not found"));
    }


// extra end point


    @GetMapping("/calculate-skill-gap/{id}")
    public ResponseEntity<?> calculateSkillGap(@PathVariable String id) {

        Integer gap = employeeService.calculateSkillGap(id);

        if (gap == null) {

            return ResponseEntity.status(400).body(new ApiResponse("Employee ID not found"));
        }

        return ResponseEntity.status(200).body(gap);
    }



    @GetMapping("/get-by-department/{department}")
    public ResponseEntity<?> getByDepartment(@PathVariable String department) {

        ArrayList<Employee> employees = employeeService.getByDepartment(department);

        return ResponseEntity.status(200).body(employees);
    }



    @GetMapping("/get-training-priority")
    public ResponseEntity<?> getTrainingPriority() {

        ArrayList<Employee> employees = employeeService.getTrainingPriority();

        return ResponseEntity.status(200).body(employees);
    }



    @GetMapping("/get-achieved-target")
    public ResponseEntity<?> getAchievedTarget() {

        ArrayList<Employee> employees = employeeService.getAchievedTarget();

        return ResponseEntity.status(200).body(employees);
    }
}
