
package com.divyansh.studentapi.controller;

import com.divyansh.studentapi.model.Student;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @GetMapping("/hello")
    public String hello() {
        return "Welcome to Student Management API!" ;
    }

    @GetMapping("/hi")
    public   String hi()
    {
        return "Happy to see you here";
    }

    @GetMapping("/students/{id}")
    public String getStudents(@PathVariable int id ){
        return "Student id  :" + id;
    }

    @GetMapping("/students/search")
    public String searchStudent(@RequestParam int age){
        return "Student age :" +  age;
    }

    @PostMapping("/students")
    public String addName(@RequestBody Student student ){
        return "Student added " + student.getName();
    }
}


