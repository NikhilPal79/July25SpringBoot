package DemoApp.July25.Model;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Game {

    private Team team1;
    private Team team2;


    public Game(@Qualifier("argentina") Team team1,@Qualifier("spain")Team team2) {
        this.team1 = team1;
        this.team2 = team2;
    }

    public Team playGame(){
        System.out.println("Game Started");
        System.out.println("Team 1 : " + team1.getName());
        System.out.println("Team 2 : " + team2.getName());
        return Math.random() < 0.5 ? team1 : team2;
    }

    @PostConstruct
    public void initGame(){
        System.out.println("----------------------------------------------------");
        System.out.println("----------------GAME WILL START SOON-----------------");
        System.out.println("----------------------------------------------------");
    }


    @PreDestroy
    public void destroyGame(){
        System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^^^^^^^^^GAME OVER ^^^^^^^^^^^^^^^^^^^^^^^^^");
        System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
    }
}
