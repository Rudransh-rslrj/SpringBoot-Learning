package in.rslrj.crudDtodemo.controller;


import in.rslrj.crudDtodemo.dto.CreateStudentRequestDto;
import in.rslrj.crudDtodemo.dto.CreateStudentResponseDto;
import in.rslrj.crudDtodemo.dto.UpdateStudentRequestDto;
import in.rslrj.crudDtodemo.dto.UpdateStudentResponseDto;
import in.rslrj.crudDtodemo.exception.ResourceNotFoundException;
import in.rslrj.crudDtodemo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/students")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<CreateStudentResponseDto> createStudent(@Valid @RequestBody CreateStudentRequestDto createStudentRequestDto) {
        CreateStudentResponseDto studentResponse = studentService.createStudent(createStudentRequestDto);

        return ResponseEntity.ok(studentResponse);

    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDto> getStudent (@PathVariable Long id ) throws ResourceNotFoundException {
        CreateStudentResponseDto studentResp=studentService.getStudent(id);
        if(studentResp==null) {
//            return ResponseEntity
//                    .status(HttpStatus.NOT_FOUND)
//                    .body(null);
            return ResponseEntity.notFound().build();
        }
//        return ResponseEntity
//                .status(HttpStatus.OK)
//                .body(studentResp);
        return ResponseEntity.ok(studentResp);
    }
    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent() {
        List<CreateStudentResponseDto> studentList=studentService.getAllStudent();
        if(studentList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@PathVariable Long id,
                                                                  @RequestBody UpdateStudentRequestDto studentReq) throws ResourceNotFoundException {
        UpdateStudentResponseDto studentResp=studentService.updateStudent(id,studentReq);
        if(studentResp==null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) throws ResourceNotFoundException {
        studentService.deleteStudent(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoft(@PathVariable Long id) throws ResourceNotFoundException {
        studentService.deleteStudentSoft(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}
