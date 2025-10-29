package com.ems.ems_platform.service;



import com.ems.ems_platform.model.Employee;
import com.ems.ems_platform.repository.EmployeeRepository;
import com.ems.ems_platform.kafka.producer.EmployeeProducer;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeProducer producer;

    public EmployeeService(EmployeeRepository repository, EmployeeProducer producer) {
        this.repository = repository;
        this.producer = producer;
    }

    public Employee createEmployee(Employee emp) {
        Employee saved = repository.save(emp);
        producer.sendEmployeeEvent(saved);
        return saved;
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }
}

