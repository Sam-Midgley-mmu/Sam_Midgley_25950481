package uk.ac.mmu.game.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import uk.ac.mmu.game.board.Board;
import uk.ac.mmu.game.dice.DiceShaker;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.player.PlayerColour;
import uk.ac.mmu.game.rules.endRules.ExactEndRule;
import uk.ac.mmu.game.rules.hitRules.BasicHitRule;

class GameTest {

  @Test
  void gameStartsReady() {
    Game game = game(PlayerColour.RED, 1, () -> 1);

    assertEquals(GameState.READY, game.getState());
  }

  @Test
  void redWinFinishesGame() {
    Game game = game(PlayerColour.RED, 1, () -> 1);

    game.play();

    assertEquals(GameState.FINISHED, game.getState());
  }

  @Test
  void blueWinFinishesGame() {
    Game game = game(PlayerColour.BLUE, 2, () -> 1);

    game.play();

    assertEquals(GameState.FINISHED, game.getState());
  }

  @Test
  void completedGameCannotBePlayedAgain() {
    AtomicInteger rolls = new AtomicInteger();
    DiceShaker diceShaker =
        () -> {
          if (rolls.incrementAndGet() > 1) {
            throw new IllegalStateException("A completed game must not roll again");
          }
          return 1;
        };
    Game game = game(PlayerColour.RED, 1, diceShaker);

    game.play();

    assertThrows(IllegalStateException.class, game::play);
    assertEquals(1, rolls.get());
    assertEquals(GameState.FINISHED, game.getState());
  }

  @Test
  void exceptionMarksGameFailedAndPreventsReplay() {
    AtomicInteger rolls = new AtomicInteger();
    IllegalStateException failure = new IllegalStateException("Dice unavailable");
    Game game =
        game(
            PlayerColour.RED,
            1,
            () -> {
              rolls.incrementAndGet();
              throw failure;
            });

    assertEquals(failure, assertThrows(IllegalStateException.class, game::play));

    assertEquals(GameState.FAILED, game.getState());
    assertThrows(IllegalStateException.class, game::play);
    assertEquals(1, rolls.get());
  }

  @Test
  void concurrentPlayIsRejectedWhileGameIsInProgress()
      throws ExecutionException, InterruptedException, TimeoutException {
    CountDownLatch rollStarted = new CountDownLatch(1);
    CountDownLatch allowRoll = new CountDownLatch(1);
    DiceShaker diceShaker =
        () -> {
          rollStarted.countDown();
          try {
            if (!allowRoll.await(2, TimeUnit.SECONDS)) {
              throw new IllegalStateException("Timed out waiting to release dice roll");
            }
          } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(exception);
          }
          return 1;
        };
    Game game = game(PlayerColour.RED, 1, diceShaker);

    try (ExecutorService executor = Executors.newSingleThreadExecutor()) {
      try {
        var runningGame = executor.submit(game::play);
        assertTrue(rollStarted.await(1, TimeUnit.SECONDS));
        assertEquals(GameState.IN_PROGRESS, game.getState());
        assertThrows(IllegalStateException.class, game::play);
        assertEquals(GameState.IN_PROGRESS, game.getState());

        allowRoll.countDown();
        runningGame.get(1, TimeUnit.SECONDS);

        assertEquals(GameState.FINISHED, game.getState());
      } finally {
        allowRoll.countDown();
      }
    }
  }

  @Test
  void reentrantPlayIsRejected() {
    AtomicReference<Game> gameReference = new AtomicReference<>();
    AtomicReference<IllegalStateException> rejection = new AtomicReference<>();
    DiceShaker diceShaker =
        () -> {
          rejection.set(
              assertThrows(IllegalStateException.class, () -> gameReference.get().play()));
          return 1;
        };
    Game game = game(PlayerColour.RED, 1, diceShaker);
    gameReference.set(game);

    game.play();

    assertNotNull(rejection.get());
    assertEquals(GameState.FINISHED, game.getState());
  }

  private Game game(PlayerColour colour, int startPosition, DiceShaker diceShaker) {
    return new Game(
        new Board(1, 2, Map.of()),
        List.of(new Player(colour, startPosition)),
        diceShaker,
        new ExactEndRule(),
        new BasicHitRule());
  }
}
