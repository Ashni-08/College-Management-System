package com.ty.College.Management.System.Service;


import com.ty.College.Management.System.Entity.Department;
import com.ty.College.Management.System.Entity.Student;
import com.ty.College.Management.System.Repository.DepartmentRepository;
import com.ty.College.Management.System.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService implements StudentServiceInterface {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    public StudentService(StudentRepository studentRepository,
                          DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Student addStudent(Student student, Long departmentId) {

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        student.setDepartment(department); // ⭐ MOST IMPORTANT LINE

        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student student, Long departmentId) {

        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existing.setStudentName(student.getStudentName());
        existing.setEmail(student.getEmail());

        if (departmentId != null) {
            Department department = departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            existing.setDepartment(department);
        }

        return studentRepository.save(existing);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
