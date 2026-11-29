package com.employee.service;

import com.employee.model.Employee;
import com.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }

    public List<Employee> getAll() { return repo.findAll(); }
    public Employee getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found: " + id));
    }
    public Employee create(Employee emp) { return repo.save(emp); }
    public Employee update(Long id, Employee updated) {
        Employee existing = getById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setDepartment(updated.getDepartment());
        existing.setJobTitle(updated.getJobTitle());
        existing.setSalary(updated.getSalary());
        existing.setPhone(updated.getPhone());
        return repo.save(existing);
    }
    public void delete(Long id) { repo.deleteById(id); }
    public List<Employee> search(String name) { return repo.findByNameContainingIgnoreCase(name); }
    public List<Employee> byDepartment(String dept) { return repo.findByDepartment(dept); }
}
