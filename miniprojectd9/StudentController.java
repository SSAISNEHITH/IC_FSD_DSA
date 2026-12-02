package com.example.miniproject.controller;

import java.util.ArrayList;
import com.example.miniproject.model.Student;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/api")
public class StudentController {
    ArrayList<Student>students =new ArrayList<>();
    public StudentController(){
        students.add(new Student(1,"sai",21,"MAle","CSE","sai@gmail.com",90.5));
        students.add(new Student(101,"Rahul",21,"Male","CSE","rahul@gmail.com",85.5));
        students.add(new Student(102, "Priya", 20, "Female", "ECE", "priya@gmail.com", 92.0));
        students.add(new Student(103, "Kiran", 22, "Male", "CSE", "kiran@gmail.com", 78.5));
        students.add(new Student(104, "Sneha", 21, "Female", "IT", "sneha@gmail.com", 88.0));
    }
    @GetMapping ("/students")
    public ArrayList<Student> getAllStudents(){
        return students;
    }
    @GetMapping ("/{id}")
    public Student getStudentById(@PathVariable int id){
        for(Student student:students){
            if(student.getStudentId()==id){
                return student;
            }
        }
        return null;
    }
    @GetMapping ("/department")
    public ArrayList<Student> getByDepartment(@RequestParam  String department){
        ArrayList<Student> resultArrayList = new ArrayList<>();
        for(Student s:students){
            if(s.getDepartment().equals(department)){
                resultArrayList.add(s);
            }
        }
        return resultArrayList;
    }
    @GetMapping("/search")
    public ArrayList<Student> searchByName(@RequestParam String name) {
        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getStudentName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/filter")
    public ArrayList<Student> filterByMarks(@RequestParam double minMarks) {
        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() >= minMarks) {
                result.add(s);
            }
        }

        return result;
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }

        students.add(student);
        return "Student added successfully";
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.setStudentName(student.getStudentName());
                s.setAge(student.getAge());
                s.setGender(student.getGender());
                s.setDepartment(student.getDepartment());
                s.setEmail(student.getEmail());
                s.setMarks(student.getMarks());

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                students.remove(s);
                return "Student deleted successfully";
            }
        }

        return "Student not found";
    }

    @GetMapping("/count")
    public int countStudents() {
        return students.size();
    }

    @GetMapping("/above90")
    public ArrayList<Student> getAbove90() {
        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() > 90) {
                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/filter/department-gender")
    public ArrayList<Student> filterByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(department) &&
                s.getGender().equalsIgnoreCase(gender)) {
                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/highest")
    public Object getHighestMarks() {
        if (students.isEmpty()) {
            return "No students available";
        }

        Student highest = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > highest.getMarks()) {
                highest = s;
            }
        }

        return highest;
    }

    @GetMapping("/average")
    public double getAverageMarks() {
        if (students.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Student s : students) {
            total += s.getMarks();
        }

        return total / students.size();
    }
}


