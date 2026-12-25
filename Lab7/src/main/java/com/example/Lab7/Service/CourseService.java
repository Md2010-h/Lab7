package com.example.Lab7.Service;


import com.example.Lab7.Model.Course;
import com.example.Lab7.Model.Employee;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final EmployeeService employeeService;

    ArrayList<Course> courses = new ArrayList<>();


    public ArrayList<Course> getCourse() {

        return courses;
    }


    public void addCourse(Course course) {

        courses.add(course);
    }


    public boolean updateCourse(String id, Course course) {

        for (int i = 0; i < courses.size(); i++) {

            if (courses.get(i).getId().equalsIgnoreCase(id)) {

                course.setId(courses.get(i).getId());

                courses.set(i, course);
                return true;
            }
        }

        return false;
    }


    public boolean deleteCourse(String id) {

        for (int i = 0; i < courses.size(); i++) {

            if (courses.get(i).getId().equalsIgnoreCase(id)) {

                courses.remove(i);
                return true;
            }
        }

        return false;
    }


    // extra end point



    public ArrayList<Course> getBySkill(String skill) {

        ArrayList<Course> skillList = new ArrayList<>();

        for (int i = 0; i < courses.size(); i++) {

            if (courses.get(i).getSkill().equalsIgnoreCase(skill)) {

                skillList.add(courses.get(i));
            }
        }

        return skillList;
    }



    public ArrayList<Course> getByLevel(String level) {

        ArrayList<Course> levelList = new ArrayList<>();

        for (int i = 0; i < courses.size(); i++) {

            if (courses.get(i).getLevel().equalsIgnoreCase(level)) {

                levelList.add(courses.get(i));
            }
        }

        return levelList;
    }


    public ArrayList<Course> getByDuration(int duration) {

        ArrayList<Course> durationList = new ArrayList<>();

        for (int i = 0; i < courses.size(); i++) {

            if (courses.get(i).getDuration() <= duration) {

                durationList.add(courses.get(i));
            }
        }

        return durationList;
    }



    public ArrayList<Course> recommendCourses(String employeeId) {

        ArrayList<Employee> employees = employeeService.getEmployee();

        ArrayList<Course> recommendedList = new ArrayList<>();

        for (int i = 0; i < employees.size(); i++) {

            if (employees.get(i).getId().equalsIgnoreCase(employeeId)) {

                for (int j = 0; j < courses.size(); j++) {

                    if (courses.get(j).getLevel().equalsIgnoreCase(employees.get(i).getLearningLevel())) {

                        recommendedList.add(courses.get(j));
                    }
                }

                return recommendedList;
            }
        }

        return null;
    }



}
