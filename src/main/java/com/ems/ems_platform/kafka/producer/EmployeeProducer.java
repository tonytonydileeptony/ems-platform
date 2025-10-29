package com.ems.ems_platform.kafka.producer;



import com.ems.ems_platform.model.Employee;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EmployeeProducer {

    private static final String TOPIC = "employee-topic";
    private final KafkaTemplate<String, Employee> kafkaTemplate;

    public EmployeeProducer(KafkaTemplate<String, Employee> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEmployeeEvent(Employee emp) {
        kafkaTemplate.send(TOPIC, emp);
        System.out.println("📤 Sent employee event: " + emp);
    }
}

