package com.ty.College.Management.System.Controller;

import com.ty.College.Management.System.Entity.Student;
import com.ty.College.Management.System.Service.StudentServiceInterface;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentServiceInterface studentService;

    public StudentController(StudentServiceInterface studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/{departmentId}")
    public Student addStudent(@RequestBody Student student,
                              @PathVariable Long departmentId) {
        return studentService.addStudent(student, departmentId);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PutMapping("/{id}/{departmentId}")
    public Student updateStudent(@PathVariable Long id,
                                 @PathVariable Long departmentId,
                                 @RequestBody Student student) {
        return studentService.updateStudent(id, student, departmentId);
    }
  

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }
}
