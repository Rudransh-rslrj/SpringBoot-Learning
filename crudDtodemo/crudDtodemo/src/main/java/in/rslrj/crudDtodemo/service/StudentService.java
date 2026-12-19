package in.rslrj.crudDtodemo.service;

import in.rslrj.crudDtodemo.dto.CreateStudentRequestDto;
import in.rslrj.crudDtodemo.dto.CreateStudentResponseDto;
import in.rslrj.crudDtodemo.dto.UpdateStudentRequestDto;
import in.rslrj.crudDtodemo.dto.UpdateStudentResponseDto;
import in.rslrj.crudDtodemo.entity.Student;
import in.rslrj.crudDtodemo.exception.DuplicateResourceException;
import in.rslrj.crudDtodemo.exception.ResourceNotFoundException;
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
         if(emailExists(student)){
             throw new DuplicateResourceException("Email already with email : "+student.getEmail());
         }

         Student studentResponse=studentRepository.save(student);
         return create_mapToDto(studentResponse);
    }

    public CreateStudentResponseDto getStudent(Long id) throws ResourceNotFoundException {
//        Optional<Student> studentResp=studentRepository.findByIdAndDeletedIsFalse(id);
//        if(studentResp.isPresent()){
//            return create_mapToDto(studentResp.get());
//        }

        Student resp=studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(()->new ResourceNotFoundException("couldnt find the student with id : "+id));
        return create_mapToDto(resp);
    }

    public List<CreateStudentResponseDto> getAllStudent(){
        List<CreateStudentResponseDto> studentList=studentRepository.findByDeletedIsFalse()
                .stream()
                .map(x->create_mapToDto(x))
                .toList();

        return studentList;
    }
    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto studentReq) throws ResourceNotFoundException {
        Student existingStudent=studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(()->new ResourceNotFoundException("student doesn't exist"));

        Student studentToSave=existingStudent;
        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setUpdatedAt(LocalDateTime.now());

        Student newStudent= studentRepository.save(studentToSave);


        return update_mapToDto(newStudent);

    }

    public void deleteStudent(Long id) throws ResourceNotFoundException {
        Student student=studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(()->new ResourceNotFoundException("student doesn't exist"));

        studentRepository.delete(student);

    }

    public void deleteStudentSoft(Long id) throws ResourceNotFoundException {
        Student student=studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(()->new ResourceNotFoundException("student doesn't exist"));

        student.setDeleted(true);
        studentRepository.save(student);

    }

    private Student create_mapToEntity(CreateStudentRequestDto createStudentRequestDto){
        Student student=new Student();
        student.setName(createStudentRequestDto.getName());
        student.setEmail(createStudentRequestDto.getEmail());
        student.setSubject(createStudentRequestDto.getSubject());
        student.setRollNo(createStudentRequestDto.getRollNo());
        student.setAge(createStudentRequestDto.getAge());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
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

    private boolean emailExists(Student student){
        return studentRepository.existsByEmail(student.getEmail())==true;


    }
}
