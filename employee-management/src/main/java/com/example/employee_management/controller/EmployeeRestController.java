package com.example.employee_management.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeRestController {

    private final EmployeeService service;

    public EmployeeRestController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        return service.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Employee employee) {
        if (service.emailExists(employee.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("An employee with this email already exists.");
        }
        return ResponseEntity.ok(service.saveEmployee(employee));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Employee employee) {
        if (service.getEmployeeById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        if (service.emailExistsForOther(employee.getEmail(), id)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("An employee with this email already exists.");
        }
        employee.setId(id);
        return ResponseEntity.ok(service.saveEmployee(employee));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.getEmployeeById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        service.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}