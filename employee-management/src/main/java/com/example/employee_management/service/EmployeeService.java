package com.example.employee_management.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
            public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    public boolean emailExists(String email) {
        return repository.existsByEmailIgnoreCase(email);
    }

    public boolean emailExistsForOther(String email, Long id) {
        return repository.existsByEmailIgnoreCaseAndIdNot(email, id);
    }
}
