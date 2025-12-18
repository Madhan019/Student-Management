package sboot.Student;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;


@Controller
@RequestMapping("/students")
public class StudentController {
@Autowired
private StudentService studentService;
@GetMapping
public String listStudents(@RequestParam(required = false) String name,
		@RequestParam(required = false)Long id, Model model) {
List<Student>students;
if(name!=null && !name.isEmpty()) {
	students=studentService.searchStudentsByName(name);
}
else if(id!=null) {
	Optional<Student> studentOptional=studentService.searchStudentsById(id);
	students=studentOptional.map(List::of).orElse(List.of());
}
else {
	students=studentService.getAllStudents();
}
model.addAttribute("students",students);
return "students";
}
@GetMapping("/add")
public String showAddForm(Model model) {
	model.addAttribute("student",new Student());
	return "add-student";
}
@PostMapping("/add")
public String addStudent(@ModelAttribute Student student) {
	studentService.savestudent(student);
	return "redirect:/students";
}
@GetMapping("/edit/{id}")
public String studentOptional(@PathVariable Long id,Model model) {
Optional<Student> studentOptional=studentService.searchStudentsById(id);
if(studentOptional.isPresent()) {
	model.addAttribute("student", studentOptional.get());
	return "edit-student";
}
else {
	return "redirect:/students";
}}
@PostMapping("/edit/{id}")
public String updateStudent(@PathVariable Long id,@ModelAttribute Student student) {
student.setId(id);
studentService.savestudent(student);
return "redirect:/students";
}
@GetMapping("/delete/{id}")
public String deleteStudent(@PathVariable Long id) {
	studentService.deleteStudent(id);
	return "redirect:/students";
}
}
