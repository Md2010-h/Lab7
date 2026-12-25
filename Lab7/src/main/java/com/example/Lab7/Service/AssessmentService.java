package com.example.Lab7.Service;


import com.example.Lab7.Model.Assessment;
import com.example.Lab7.Model.Employee;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class AssessmentService {


    private final EmployeeService employeeService;

    ArrayList<Assessment> assessments = new ArrayList<>();

    public ArrayList<Assessment> getAssessment() {
        return assessments;
    }


    public void addAssessment(Assessment assessment) {
        assessments.add(assessment);
    }


    public boolean updateAssessment(String id, Assessment assessment) {

        for (int i = 0; i < assessments.size(); i++) {

            if (assessments.get(i).getId().equalsIgnoreCase(id)) {

                assessment.setId(assessments.get(i).getId());
                assessments.set(i, assessment);
                return true;
            }
        }

        return false;
    }


    public boolean deleteAssessment(String id) {

        for (int i = 0; i < assessments.size(); i++) {

            if (assessments.get(i).getId().equalsIgnoreCase(id)) {

                assessments.remove(i);
                return true;
            }
        }

        return false;
    }


    // extra end point


    public ArrayList<Assessment> getByEmployeeId(String employeeId) {

        ArrayList<Assessment> employeeList = new ArrayList<>();

        for (int i = 0; i < assessments.size(); i++) {

            if (assessments.get(i).getEmployeeId().equalsIgnoreCase(employeeId)) {

                employeeList.add(assessments.get(i));
            }
        }

        return employeeList;
    }


    public Integer measureLearningImpact(String id) {

        for (int i = 0; i < assessments.size(); i++) {

            if (assessments.get(i).getId().equalsIgnoreCase(id)) {

                return assessments.get(i).getAfterScore()
                        - assessments.get(i).getBeforeScore();
            }
        }

        return null;
    }


    public Double getCourseEffectiveness(String courseId) {

        double sum = 0;
        int count = 0;

        for (int i = 0; i < assessments.size(); i++) {

            if (assessments.get(i).getCourseId().equalsIgnoreCase(courseId)) {

                sum = sum + (assessments.get(i).getAfterScore()
                        - assessments.get(i).getBeforeScore());

                count++;
            }
        }

        if (count == 0) {
            return null;
        }

        return sum / count;
    }

    public boolean promoteEmployee(String employeeId, int score) {

        ArrayList<Employee> employees = employeeService.getEmployee();

        for (int i = 0; i < employees.size(); i++) {

            if (employees.get(i).getId().equalsIgnoreCase(employeeId)) {

                if (employees.get(i).getLearningLevel().equals("beginner")
                        && score > 60) {

                    employees.get(i).setLearningLevel("intermediate");
                    return true;

                } else if (employees.get(i).getLearningLevel().equals("intermediate")
                        && score > 85) {

                    employees.get(i).setLearningLevel("advanced");
                    return true;
                }
            }
        }

        return false;
    }



}
