package DemoApp.July25.Model;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Data
public class Employee {

    @Value("${employee.fistName}")
    private String firstName;
    @Value("${employee.lastName}")
    private String lastName;
    @Value("${employee.email}")
    private String email;
    @Value("${employee.salary}")
    private double salary;

}
