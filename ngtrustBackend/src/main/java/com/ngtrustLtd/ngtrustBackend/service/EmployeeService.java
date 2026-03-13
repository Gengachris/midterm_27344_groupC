package com.ngtrustLtd.ngtrustBackend.service;

import com.ngtrustLtd.ngtrustBackend.model.*;
import com.ngtrustLtd.ngtrustBackend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private StockReportRepository stockReportRepository;

    public String saveEmployee(String name, String email, String phone, Long departmentId, Long userId) {
        try {
            if (employeeRepository.existsByEmail(email)) {
                return "Employee with this email already exists";
            }

            Department department = null;
            if (departmentId != null) {
                department = departmentRepository.findById(departmentId).orElse(null);
                if (department == null) {
                    return "Department not found";
                }
            }

            Users user = null;
            if (userId != null) {
                user = usersRepository.findById(userId).orElse(null);
                if (user == null) {
                    return "User not found";
                }
            }

            Employee employee = new Employee();
            employee.setName(name);
            employee.setEmail(email);
            employee.setPhone(phone);
            employee.setDepartment(department);
            employee.setUser(user);

            employeeRepository.save(employee);
            return "Employee created successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public List<Employee> getAllEmployees() {
        try {
            return employeeRepository.findAll();
        } catch (Exception e) {
            return null;
        }
    }

    public Employee getEmployeeById(Long id) {
        try {
            return employeeRepository.findById(id).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    public Employee getEmployeeByEmail(String email) {
        try {
            return employeeRepository.findByEmail(email);
        } catch (Exception e) {
            return null;
        }
    }

    public List<Employee> getEmployeesByDepartment(Long departmentId) {
        try {
            Department department = departmentRepository.findById(departmentId).orElse(null);
            if (department == null) {
                return null;
            }
            return employeeRepository.findByDepartment(department);
        } catch (Exception e) {
            return null;
        }
    }

    public String updateEmployee(Long id, String name, String email, String phone, Long departmentId) {
        try {
            Employee employee = employeeRepository.findById(id).orElse(null);
            if (employee == null) {
                return "Employee not found";
            }

            if (email != null && !email.equals(employee.getEmail())) {
                if (employeeRepository.existsByEmail(email)) {
                    return "Employee with this email already exists";
                }
                employee.setEmail(email);
            }

            if (name != null) {
                employee.setName(name);
            }

            if (phone != null) {
                employee.setPhone(phone);
            }

            if (departmentId != null) {
                Department department = departmentRepository.findById(departmentId).orElse(null);
                if (department == null) {
                    return "Department not found";
                }
                employee.setDepartment(department);
            }

            employeeRepository.save(employee);
            return "Employee updated successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    public String deleteEmployee(Long id) {
        try {
            Employee employee = employeeRepository.findById(id).orElse(null);
            if (employee == null) {
                return "Employee not found";
            }

            stockReportRepository.deleteAll(stockReportRepository.findByEmployee(employee));

            employeeRepository.delete(employee);
            return "Employee deleted successfully";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
