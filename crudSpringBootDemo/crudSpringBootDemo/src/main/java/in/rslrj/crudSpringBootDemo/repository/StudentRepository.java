package in.rslrj.crudSpringBootDemo.repository;


import in.rslrj.crudSpringBootDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

 @Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
