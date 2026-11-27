package uk.ac.mmu.game;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.game.factories.BasicGameFactory;
import uk.ac.mmu.game.game.factories.ExactEndGameFactory;
import uk.ac.mmu.game.game.factories.LargeBoardGameFactory;
import uk.ac.mmu.game.game.factories.RuleVariationGameFactory;

@SpringBootApplication
public class Main {

  static void main(String[] args) {
    ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);

    Game game = context.getBean(BasicGameFactory.class).createGame();
    System.out.println("Basic game created:");
    game.play();

    game = context.getBean(ExactEndGameFactory.class).createGame();
    System.out.println("Exact end game created:");
    game.play();

    game = context.getBean(LargeBoardGameFactory.class).createGame();
    System.out.println("Large board game created:");
    game.play();

    game = context.getBean(RuleVariationGameFactory.class).createGame();
    System.out.println("All rule variation game created:");
    game.play();
  }
}
