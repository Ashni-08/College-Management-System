package com.ty.College.Management.System.Repository;

import com.ty.College.Management.System.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}

