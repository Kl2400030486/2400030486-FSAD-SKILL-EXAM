package RestfulCURD.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import RestfulCURD.Model.Student;

@RestController
@RequestMapping("/students")
public class StudentController {

    @GetMapping("/{id}")
    public Student getData(@PathVariable int id) {
        Student s = new Student();
        s.setId(id);
        s.setName("Venkat");
        s.setCgpa(8.6);
        s.setDropout(false);
        return s;
    }

    // To perform create operation
    @PostMapping("/add")
    public String addStudent(@RequestBody Student s) {
        return "Data added : \n" +
                "Student Id = " + s.getId() + "\n" +
                "Student Name : " + s.getName() + "\n" +
                "Student Cgpa : " + s.getCgpa() + "\n" +
                "Student dropout status : " + s.isDropout();  // ✅ fixed
    }

    @DeleteMapping("/del/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        return ResponseEntity.ok("Student data " + id + " deleted");
    }
    @PutMapping("/update/{name}")
    public String updateStudent(@PathVariable String name, @RequestBody Student s) {

        s.setName(name);

        return "Student Id updated = " + s.getId() + "\n" +
                "Student Name : " + s.getName() + "\n" +
                "Student Cgpa : " + s.getCgpa() + "\n" +
                "Student dropout status : " + s.isDropout();
    }

}
