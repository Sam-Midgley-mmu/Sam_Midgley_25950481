package uk.ac.mmu.game.game.factories;

import java.util.List;
import java.util.function.Supplier;
import uk.ac.mmu.game.board.Board;
import uk.ac.mmu.game.board.BoardFactory;
import uk.ac.mmu.game.dice.factories.DiceShakerFactory;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.rules.endRules.EndRule;
import uk.ac.mmu.game.rules.hitRules.HitRule;

public class ConfigurableGameFactory implements GameFactory {
  private final BoardFactory boardFactory;
  private final DiceShakerFactory diceShakerFactory;
  private final EndRule endRule;
  private final HitRule hitRule;
  private final Supplier<List<Player>> playersSupplier;

  public ConfigurableGameFactory(
      BoardFactory boardFactory,
      DiceShakerFactory diceShakerFactory,
      EndRule endRule,
      HitRule hitRule,
      Supplier<List<Player>> playersSupplier) {
    this.boardFactory = boardFactory;
    this.diceShakerFactory = diceShakerFactory;
    this.endRule = endRule;
    this.hitRule = hitRule;
    this.playersSupplier = playersSupplier;
  }

  @Override
  public Game createGame() {
    Board board = boardFactory.createBoard();
    return new Game(board, playersSupplier.get(), diceShakerFactory.create(), endRule, hitRule);
  }
}
