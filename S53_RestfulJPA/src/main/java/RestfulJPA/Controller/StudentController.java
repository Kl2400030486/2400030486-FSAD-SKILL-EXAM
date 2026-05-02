package RestfulJPA.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import RestfulJPA.Model.Student;
import RestfulJPA.Repository.StudentRepository;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentRepository studentRepository;

    // 🔹 Save student
    @PostMapping("/save")
    public ResponseEntity<String> saveStudent(@RequestBody Student s) {
        studentRepository.save(s);
        return ResponseEntity.ok("Student data saved successfully");
    }

    // 🔹 Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable int id) {
        Optional<Student> s = studentRepository.findById(id);
        return s.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Get all students
    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}