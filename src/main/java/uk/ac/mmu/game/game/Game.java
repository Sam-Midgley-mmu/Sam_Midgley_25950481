package uk.ac.mmu.game.game;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import uk.ac.mmu.game.board.Board;
import uk.ac.mmu.game.dice.DiceShaker;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.player.PlayerColour;
import uk.ac.mmu.game.rules.endRules.EndRule;
import uk.ac.mmu.game.rules.hitRules.HitRule;

public class Game {

  private final Board board;
  private final List<Player> players;
  private final DiceShaker diceShaker;
  private final EndRule endRule;
  private final HitRule hitRule;
  private final AtomicReference<GameState> state = new AtomicReference<>(GameState.READY);

  public Game(
      Board board, List<Player> players, DiceShaker diceShaker, EndRule endRule, HitRule hitRule) {

    this.board = board;
    this.players = players;
    this.diceShaker = diceShaker;
    this.endRule = endRule;
    this.hitRule = hitRule;

    if (this.players.isEmpty()) {
      throw new IllegalArgumentException("A game needs at least one player");
    }
  }

  public GameState getState() {
    return state.get();
  }

  public void play() {
    if (!state.compareAndSet(GameState.READY, GameState.IN_PROGRESS)) {
      throw new IllegalStateException("Game cannot be played from state " + state.get());
    }

    try {
      List<List<Integer>> routes = new ArrayList<>();
      for (Player player : players) {
        routes.add(board.getRoute(player.getColour()));
      }

      int currentPlayer = 0;

      while (true) {
        Player player = players.get(currentPlayer);
        int roll = diceShaker.roll();

        int before = player.getPosition();
        List<Integer> route = routes.get(currentPlayer);
        int endPosition;
        int after;

        if (route == null) {
          endPosition = getEndPosition(player);
          int movement = getMovement(player, roll);
          after = endRule.apply(before, movement, endPosition);
        } else {
          int endIndex = route.size() - 1;
          endPosition = route.get(endIndex);
          int afterIndex = endRule.apply(route.indexOf(before), roll, endIndex);
          after = route.get(afterIndex);
        }

        boolean teleport = false;
        if (board.hasWormhole(after)) {
          int entry = after;
          after = board.teleport(entry);
          teleport = true;
        }

        boolean occupied = false;
        for (Player other : players) {
          if (other != player && hitRule.hitRule(after, other.getPosition())) {
            occupied = true;
            break;
          }
        }

        if (occupied) {
          after = before;
        }

        player.moveTo(after);

        System.out.printf(
            "%s rolls %d: %d -> %d%s%s%n",
            player.getColour(),
            roll,
            before,
            after,
            teleport ? " (Space 19 Wormhole hit! Warped to 14)" : "",
            occupied ? " (Space occupied, turn forfeited)" : "");

        if (after == endPosition) {
          state.set(GameState.FINISHED);
          System.out.println(player.getColour() + " wins!");
          return;
        }

        currentPlayer = (currentPlayer + 1) % players.size();
      }
    } catch (RuntimeException | Error exception) {
      state.compareAndSet(GameState.IN_PROGRESS, GameState.FAILED);
      throw exception;
    }
  }

  private int getEndPosition(Player player) {
    if (player.getColour() == PlayerColour.RED) {
      return board.getEndPositionForRed();
    }

    if (player.getColour() == PlayerColour.BLUE) {
      return board.getEndPositionForBlue();
    }

    return board.getEndPositionForRed();
  }

  private int getMovement(Player player, int roll) {
    if (player.getColour() == PlayerColour.BLUE || player.getColour() == PlayerColour.YELLOW) {
      return -roll;
    }

    return roll;
  }
}
