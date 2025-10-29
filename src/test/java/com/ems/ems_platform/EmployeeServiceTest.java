package com.ems.ems_platform;



import com.ems.ems_platform.model.Employee;
import com.ems.ems_platform.repository.EmployeeRepository;
import com.ems.ems_platform.kafka.producer.EmployeeProducer;
import com.ems.ems_platform.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class EmployeeServiceTest {

    @Test
    void testCreateEmployee() {
        EmployeeRepository repo = Mockito.mock(EmployeeRepository.class);
        EmployeeProducer producer = Mockito.mock(EmployeeProducer.class);
        EmployeeService service = new EmployeeService(repo, producer);

        Employee emp = new Employee("1", "Alice", "IT", 90000);
        Mockito.when(repo.save(emp)).thenReturn(emp);

        Employee result = service.createEmployee(emp);
        assertThat(result.getName()).isEqualTo("Alice");
    }

    @Test
    void testGetAllEmployees() {
        EmployeeRepository repo = Mockito.mock(EmployeeRepository.class);
        EmployeeProducer producer = Mockito.mock(EmployeeProducer.class);
        EmployeeService service = new EmployeeService(repo, producer);

        Mockito.when(repo.findAll()).thenReturn(List.of(new Employee("1", "Bob", "HR", 80000)));

        assertThat(service.getAllEmployees()).hasSize(1);
    }
}
