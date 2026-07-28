package DemoApp.July25.Model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Argentina implements Team{

    @Value("${team.team1:Canada}")
    private String name;

    @Override
    public String getName() {
        return "Argentina";
    }
}
