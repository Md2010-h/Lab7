package com.example.Lab7.Service;


import com.example.Lab7.Model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
@Service
public class EmployeeService {

    ArrayList<Employee> employees = new ArrayList<>();

    public ArrayList<Employee> getEmployee() {
        return employees;
    }


    public void addEmployee(Employee employee) {

        employee.setLearningLevel("beginner");
        employees.add(employee);
    }


    public boolean updateEmployee(String id, Employee employee) {

        for (int i = 0; i < employees.size(); i++) {

            if (employees.get(i).getId().equalsIgnoreCase(id)) {

                employee.setId(employees.get(i).getId());
                employee.setLearningLevel(employees.get(i).getLearningLevel());

                employees.set(i, employee);
                return true;
            }
        }

        return false;
    }


    public boolean deleteEmployee(String id) {

        for (int i = 0; i < employees.size(); i++) {

            if (employees.get(i).getId().equalsIgnoreCase(id)) {

                employees.remove(i);
                return true;
            }
        }

        return false;
    }


// extra end point


    public Integer calculateSkillGap(String id) {

        for (int i = 0; i < employees.size(); i++) {

            if (employees.get(i).getId().equalsIgnoreCase(id)) {

                int gap = employees.get(i).getTargetLevel()
                        - employees.get(i).getCurrentLevel();

                if (gap < 0) {
                    return 0;
                }

                return gap;
            }
        }

        return null;
    }



    public ArrayList<Employee> getByDepartment(String department) {

        ArrayList<Employee> departmentList = new ArrayList<>();

        for (int i = 0; i < employees.size(); i++) {

            if (employees.get(i).getDepartment().equalsIgnoreCase(department)) {

                departmentList.add(employees.get(i));
            }
        }

        return departmentList;
    }



    public ArrayList<Employee> getTrainingPriority() {

        ArrayList<Employee> priorityList = new ArrayList<>();

        for (int i = 0; i < employees.size(); i++) {

            int gap = employees.get(i).getTargetLevel()
                    - employees.get(i).getCurrentLevel();

            if (gap >= 30) {

                priorityList.add(employees.get(i));
            }
        }

        return priorityList;
    }



    public ArrayList<Employee> getAchievedTarget() {

        ArrayList<Employee> achievedList = new ArrayList<>();

        for (int i = 0; i < employees.size(); i++) {

            if (employees.get(i).getCurrentLevel()
                    >= employees.get(i).getTargetLevel()) {

                achievedList.add(employees.get(i));
            }
        }

        return achievedList;
    }

}
