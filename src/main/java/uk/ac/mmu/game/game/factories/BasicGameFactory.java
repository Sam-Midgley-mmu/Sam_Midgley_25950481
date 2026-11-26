package uk.ac.mmu.game.game.factories;

import java.util.List;
import uk.ac.mmu.game.board.Board;
import uk.ac.mmu.game.board.BoardFactory;
import uk.ac.mmu.game.dice.factories.DiceShakerFactory;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.player.PlayerFactory;
import uk.ac.mmu.game.rules.endRules.EndRule;

public class BasicGameFactory implements GameFactory {
  private final BoardFactory boardFactory;
  private final DiceShakerFactory diceShakerFactory;
  private final EndRule endRule;

  public BasicGameFactory(
          BoardFactory boardFactory, DiceShakerFactory diceShakerFactory, EndRule endRule) {
    this.boardFactory = boardFactory;
    this.diceShakerFactory = diceShakerFactory;
    this.endRule = endRule;
  }

  @Override
  public Game createGame() {
    Board board = boardFactory.createBoard();
    List<Player> players =
            List.of(PlayerFactory.createBluePlayer(), PlayerFactory.createRedPlayer());
    return new Game(board, players, diceShakerFactory.create(), endRule);
  }
}
