// Purpose: secured CRUD endpoints for employees with role-based authorization
package com.example.controller;

import com.example.entity.Employee;
import com.example.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private final EmployeeService svc;

    public EmployeeController(EmployeeService svc) { this.svc = svc; }

    // both USER and ADMIN can list
    @GetMapping
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public List<Employee> list() { return svc.findAll(); }

    // both USER and ADMIN can view
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<Employee> get(@PathVariable Long id) {
        return svc.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // only ADMIN can create
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Employee create(@RequestBody Employee e) { return svc.save(e); }

    // only ADMIN can update
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee e) {
        return svc.findById(id).map(existing -> {
            existing.setName(e.getName());
            existing.setPosition(e.getPosition());
            existing.setSalary(e.getSalary());
            svc.save(existing);
            return ResponseEntity.ok(existing);
        }).orElse(ResponseEntity.notFound().build());
    }

    // only ADMIN can delete
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return svc.findById(id).map(existing -> {
            svc.deleteById(id);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
