package com.rslrj.filterDemo.controller;


import com.rslrj.filterDemo.dto.StudentDto;
import com.rslrj.filterDemo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/students")
public class StudentController {
    StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody StudentDto student){
        studentService.createStudent(student);
        return ResponseEntity.ok("done");
    }
}
