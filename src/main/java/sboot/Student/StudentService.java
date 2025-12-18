package sboot.Student;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
@Autowired
private StudentRepository studentRepository;
public List<Student> getAllStudents(){
	return studentRepository.findAll();
}
public List<Student> searchStudentsByName(String name){
	return studentRepository.findByNameContainingIgnoreCase(name);
}
public Optional<Student> searchStudentsById(Long id){
	return studentRepository.findById(id);
}
public void savestudent(Student student) {
	studentRepository.save(student);
}
public void deleteStudent(Long id) {
	studentRepository.deleteById(id);
}
}
