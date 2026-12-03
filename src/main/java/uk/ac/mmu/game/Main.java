package uk.ac.mmu.game;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.game.factories.*;

@SpringBootApplication
public class Main {

  static void main(String[] args) {
    ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);

    Game game = context.getBean("basicGameFactory", GameFactory.class).createGame();
    System.out.println("Basic game created:");
    game.play();
/*
    game = context.getBean("exactEndGameFactory", GameFactory.class).createGame();
    System.out.println("Exact end game created:");
    game.play();
*/
    game = context.getBean("largeBoardGameFactory", GameFactory.class).createGame();
    System.out.println("Large board game created:");
    game.play();

    game = context.getBean("singleDieGameFactory", GameFactory.class).createGame();
    System.out.println("Single die game created:");
    game.play();

    game = context.getBean("ruleVariationGameFactory", GameFactory.class).createGame();
    System.out.println("All rule variation game created:");
    game.play();
  }
}

// TODO - Need to add in save functionality & replay, preferably from ID. Need to account for both in-memory (when the game is running) and persistent (when the game is saved) states. Focus on saved file.
// TODO - Need to implement a fixed dice mechanism to replay the game roll for roll and not just output the text.
// TODO - Wormholes game type into the RuleVariationGameFactory.
