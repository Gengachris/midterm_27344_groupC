package com.ngtrustLtd.ngtrustBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ngtrustLtd.ngtrustBackend.model.Employee;
import com.ngtrustLtd.ngtrustBackend.model.Department;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartment(Department department);

    Employee findByEmail(String email);

    boolean existsByEmail(String email);
}
