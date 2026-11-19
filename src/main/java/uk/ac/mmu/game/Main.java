package uk.ac.mmu.game;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.game.factories.BasicGameFactory;
import uk.ac.mmu.game.game.factories.ExactEndGameFactory;
import uk.ac.mmu.game.game.factories.GameFactory;

@SpringBootApplication
public class Main {

  static void main(String[] args) {
    SpringApplication.run(Main.class, args);

    // Create a new game
    GameFactory gameFactory = new BasicGameFactory();
    Game game = gameFactory.createGame();
    System.out.println("Basic game created");
    game.play();

    GameFactory gamefactory = new ExactEndGameFactory();
    game = gamefactory.createGame();
    System.out.println("Exact end game created");
    game.play();
  }
}
