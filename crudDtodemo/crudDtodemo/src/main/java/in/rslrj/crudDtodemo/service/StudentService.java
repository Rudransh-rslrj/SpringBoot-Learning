package in.rslrj.crudDtodemo.service;

import in.rslrj.crudDtodemo.dto.CreateStudentRequestDto;
import in.rslrj.crudDtodemo.dto.CreateStudentResponseDto;
import in.rslrj.crudDtodemo.dto.UpdateStudentRequestDto;
import in.rslrj.crudDtodemo.dto.UpdateStudentResponseDto;
import in.rslrj.crudDtodemo.entity.Student;
import in.rslrj.crudDtodemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDto createStudent(CreateStudentRequestDto createStudentRequestDto){
         Student student=create_mapToEntity(createStudentRequestDto);
         student.setCreatedAt(LocalDateTime.now());
         student.setUpdatedAt(LocalDateTime.now());
         Student studentResponse=studentRepository.save(student);
         return create_mapToDto(studentResponse);
    }

    public CreateStudentResponseDto getStudent(Long id){
        Optional<Student> studentResp=studentRepository.findByIdAndDeletedIsFalse(id);
        if(studentResp.isPresent()){
            return create_mapToDto(studentResp.get());
        }
        return null;
    }

    public List<CreateStudentResponseDto> getAllStudent(){
        List<CreateStudentResponseDto> studentList=studentRepository.findByDeletedIsFalse()
                .stream()
                .map(x->create_mapToDto(x))
                .toList();

        return studentList;
    }
    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto studentReq){
        Optional<Student> existingStudent=studentRepository.findByIdAndDeletedIsFalse(id);
        if(existingStudent.isEmpty()){
            return null;
        }
        Student studentToSave=existingStudent.get();
        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setUpdatedAt(LocalDateTime.now());


        return update_mapToDto(studentRepository.save(studentToSave));

    }

    public boolean deleteStudent(Long id){
        Boolean isStudent=studentRepository.existsById(id);
        if(!isStudent){
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }

    public boolean deleteStudentSoft(Long id){
        Optional<Student> existingStudent=studentRepository.findByIdAndDeletedIsFalse(id);
        if(existingStudent.isEmpty())return false;
        Student studentToSave=existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);

        return true;
    }

    private Student create_mapToEntity(CreateStudentRequestDto createStudentRequestDto){
        Student student=new Student();
        student.setName(createStudentRequestDto.getName());
        student.setEmail(createStudentRequestDto.getEmail());
        student.setSubject(createStudentRequestDto.getSubject());
        student.setRollNo(createStudentRequestDto.getRollNo());
        student.setAge(createStudentRequestDto.getAge());
        student.setDeleted(false);
        return student;
    }

    private CreateStudentResponseDto create_mapToDto(Student student){
        CreateStudentResponseDto createStudentResponseDto =new CreateStudentResponseDto();
        createStudentResponseDto.setId(student.getId());
        createStudentResponseDto.setName(student.getName());
        createStudentResponseDto.setEmail(student.getEmail());
        createStudentResponseDto.setSubject(student.getSubject());
        createStudentResponseDto.setAge(student.getAge());
        createStudentResponseDto.setRollNo(student.getRollNo());
        createStudentResponseDto.setMessage("student saved successfully");
        createStudentResponseDto.setCreatedAt(student.getCreatedAt());
        return createStudentResponseDto;
    }

    private Student update_mapToEntity(UpdateStudentRequestDto updateStudentRequestDto){
        Student student=new Student();
        student.setName(updateStudentRequestDto.getName());
        student.setEmail(updateStudentRequestDto.getEmail());
        student.setSubject(updateStudentRequestDto.getSubject());
        student.setRollNo(updateStudentRequestDto.getRollNo());
        return student;
    }

    private UpdateStudentResponseDto update_mapToDto(Student student){
        UpdateStudentResponseDto updateStudentResponseDto =new UpdateStudentResponseDto();
        updateStudentResponseDto.setId(student.getId());
        updateStudentResponseDto.setName(student.getName());
        updateStudentResponseDto.setEmail(student.getEmail());
        updateStudentResponseDto.setSubject(student.getSubject());
        updateStudentResponseDto.setAge(student.getAge());
        updateStudentResponseDto.setRollNo(student.getRollNo());
        updateStudentResponseDto.setMessage("student updated successfully");
        updateStudentResponseDto.setUpdatedAt(student.getUpdatedAt());
        return updateStudentResponseDto;
    }
}
