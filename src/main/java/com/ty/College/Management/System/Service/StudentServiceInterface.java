package com.ty.College.Management.System.Service;


import com.ty.College.Management.System.Entity.Student;

import java.util.List;


public interface StudentServiceInterface {

    Student addStudent(Student student, Long departmentId);
    Student updateStudent(Long id, Student student, Long departmentId);

    void deleteStudent(Long id);

    List<Student> getAllStudents();
}
