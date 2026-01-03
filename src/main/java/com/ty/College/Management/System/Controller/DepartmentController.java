package com.ty.College.Management.System.Controller;

import com.ty.College.Management.System.Entity.Department;
import com.ty.College.Management.System.Repository.DepartmentRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")


public class DepartmentController {

        private final DepartmentRepository departmentrepository;

    public DepartmentController(DepartmentRepository departmentrepository) {
        this.departmentrepository = departmentrepository;
    }
    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable int id) {
        return departmentrepository.findById((long)id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    @PostMapping
        public Department addDepartment(@RequestBody Department department) {
            return departmentrepository.save(department);
        }
    }




