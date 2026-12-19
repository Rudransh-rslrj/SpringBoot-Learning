package in.rslrj.crudDtodemo.dto;

import jakarta.validation.constraints.*;

public class CreateStudentRequestDto {

    @NotBlank(message = "name is not valid")
    @Size(min=2,max=50,message="student size must be between 2 to 50 char long")
    private String name;

    @NotNull(message = "age is required")
    @Min(value=18,message = "age should be 18 +")
    private int age;

    @NotNull(message="email cant be blank")
    @Email(message = "not a valid email")
    private String email;

    @NotNull(message = "rollno is required")
    private int rollNo;

    @NotNull(message = "subject is required")
    private String subject;

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
