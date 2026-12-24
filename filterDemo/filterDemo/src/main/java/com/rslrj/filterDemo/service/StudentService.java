package com.rslrj.filterDemo.service;

import com.rslrj.filterDemo.dto.StudentDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    public void createStudent(StudentDto student){
        System.out.println("student created");
        System.out.println("student id:"+student.getName());
        System.out.println("student email:"+student.getEmail());
    }


}
