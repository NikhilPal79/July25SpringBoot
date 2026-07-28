package DemoApp.July25.Model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Spain implements Team {


    @Value("${team.team2:USA}")
    private String name;

    @Override
    public String getName() {
        return "Spain";
    }
}
