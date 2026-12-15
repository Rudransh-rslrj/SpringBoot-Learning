package in.rslrj.crudDtodemo.controller;


import in.rslrj.crudDtodemo.dto.CreateStudentRequestDto;
import in.rslrj.crudDtodemo.dto.CreateStudentResponseDto;
import in.rslrj.crudDtodemo.dto.UpdateStudentRequestDto;
import in.rslrj.crudDtodemo.dto.UpdateStudentResponseDto;
import in.rslrj.crudDtodemo.service.StudentService;
import jakarta.validation.Valid;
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

    @PostMapping("/create")
    public ResponseEntity<CreateStudentResponseDto> createStudent(@Valid @RequestBody CreateStudentRequestDto createStudentRequestDto) {
        CreateStudentResponseDto studentResponse = studentService.createStudent(createStudentRequestDto);

        return ResponseEntity.ok(studentResponse);

    }

    @GetMapping("/get/{id}")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@PathVariable Long id ) {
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
    @GetMapping("/getAll")
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent() {
        List<CreateStudentResponseDto> studentList=studentService.getAllStudent();
        if(studentList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@PathVariable Long id,
                                                                  @RequestBody UpdateStudentRequestDto studentReq) {
        UpdateStudentResponseDto studentResp=studentService.updateStudent(id,studentReq);
        if(studentResp==null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        Boolean isDeleted=studentService.deleteStudent(id);
        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Deleted");
    }

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoft(@PathVariable Long id) {
        Boolean isDeleted=studentService.deleteStudentSoft(id);
        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok("Deleted");
    }


}
