package com.ngtrustLtd.ngtrustBackend.service;

import com.ngtrustLtd.ngtrustBackend.model.Employee;
import com.ngtrustLtd.ngtrustBackend.model.Department;
import com.ngtrustLtd.ngtrustBackend.repository.EmployeeRepository;
import com.ngtrustLtd.ngtrustBackend.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public String saveDepartment(String name, String description) {
        try {
            if (departmentRepository.existsByName(name)) {
                return "Department with this name already exists";
            }

            Department department = new Department();
            department.setName(name);
            department.setDescription(description);

            departmentRepository.save(department);
            return "Department created successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public List<Department> getAllDepartments() {
        try {
            return departmentRepository.findAll();
        } catch (Exception e) {
            return null;
        }
    }

    public Department getDepartmentById(Long id) {
        try {
            return departmentRepository.findById(id).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public Department getDepartmentByName(String name) {
        try {
            return departmentRepository.findByName(name);
        } catch (Exception e) {
            return null;
        }
    }

    public String updateDepartment(Long id, String name, String description) {
        try {
            Department department = departmentRepository.findById(id).orElse(null);
            if (department == null) {
                return "Department not found";
            }

            if (name != null && !name.equals(department.getName())) {
                if (departmentRepository.existsByName(name)) {
                    return "Department with this name already exists";
                }
                department.setName(name);
            }

            if (description != null) {
                department.setDescription(description);
            }

            departmentRepository.save(department);
            return "Department updated successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public String deleteDepartment(Long id) {
        try {
            Department department = departmentRepository.findById(id).orElse(null);
            if (department == null) {
                return "Department not found";
            }

            List<Employee> employees = employeeRepository.findByDepartment(department);
            for (Employee employee : employees) {
                employee.setDepartment(null);
            }
            employeeRepository.saveAll(employees);

            departmentRepository.delete(department);
            return "Department deleted successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
