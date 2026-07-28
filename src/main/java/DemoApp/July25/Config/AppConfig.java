/*
package DemoApp.July25.Config;

import DemoApp.July25.Model.Argentina;
import DemoApp.July25.Model.Game;
import DemoApp.July25.Model.Spain;
import DemoApp.July25.Model.Team;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    public Team spain(){
        return new Spain();
    }

    @Bean
    public Team argentina(){
        return new Argentina();
    }

    @Bean
    @Scope("prototype")
    public Game game(){
        return new Game(spain(),argentina());
    }
}
*/
