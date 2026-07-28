package DemoApp.July25;

import DemoApp.July25.Model.Employee;
import DemoApp.July25.Model.Game;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class July25Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext applicationContext = SpringApplication.run(July25Application.class, args);
		Game game1 = applicationContext.getBean(Game.class);
		System.out.println(game1);
		System.out.println(game1.playGame().getName());
		System.out.println();

		Game game2 = applicationContext.getBean(Game.class);
		System.out.println(game2);
		System.out.println(game2.playGame().getName());

		Employee employee = applicationContext.getBean(Employee.class);
		System.out.println(employee.getFirstName());
		System.out.println(employee.getLastName());
		System.out.println(employee.getEmail());
		System.out.println(employee.getSalary());
	}

}
