
package com.divyansh.studentapi.controller;

import com.divyansh.studentapi.model.Student;
import com.divyansh.studentapi.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

   private final StudentRepository studentRepository;

   public StudentController(StudentRepository studentRepository){
       this.studentRepository = studentRepository;
   }



    @GetMapping("/students")
    public List<Student> getallstudent() {

        return studentRepository.findAll();
    }

    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable int id) {
        return studentRepository.findById(id).orElse(null);
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody  Student student){
       return studentRepository.save(student);
    }

    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable int id ,@RequestBody Student upStudent){
       Student existingStudent = studentRepository.findById(id).orElse(null);

       if(existingStudent == null){
           return null;
       }

       existingStudent.setName(upStudent.getName());
       existingStudent.setAge(upStudent.getAge());
       existingStudent.setEmail(upStudent.getEmail());
       existingStudent.setCourse(upStudent.getCourse());

       return studentRepository.save(existingStudent);
    }

    @PatchMapping("/students/{id}")
    public Student patchStudent(@PathVariable int id , @RequestBody Student paStudent){

        Student existingStudent = studentRepository.findById(id).orElse(null);

        if (existingStudent == null) {
            return null;
        }
        if (paStudent.getName() != null) {
            existingStudent.setName(paStudent.getName());
        }

        if (paStudent.getEmail() != null) {
            existingStudent.setEmail(paStudent.getEmail());
        }

        if (paStudent.getAge() != null) {
            existingStudent.setAge(paStudent.getAge());
        }

        if (paStudent.getCourse() != null) {
            existingStudent.setCourse(paStudent.getCourse());
        }

        return studentRepository.save(existingStudent);
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {

        if (!studentRepository.existsById(id)) {
            return "Student not found";
        }

        studentRepository.deleteById(id);

        return "Student deleted successfully";
    }
}


