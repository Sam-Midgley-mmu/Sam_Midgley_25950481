package uk.ac.mmu.game.game.factories;

import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import uk.ac.mmu.game.board.BoardFactory;
import uk.ac.mmu.game.dice.factories.DiceShakerFactory;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.player.PlayerColour;
import uk.ac.mmu.game.rules.endRules.EndRule;
import uk.ac.mmu.game.rules.hitRules.HitRule;

public class RuleVariationGameFactory implements GameFactory {
  private final BoardFactory boardFactory;
  private final DiceShakerFactory diceShakerFactory;
  private final EndRule endRule;
  private final HitRule hitRule;

  public RuleVariationGameFactory(
      BoardFactory boardFactory,
      @Qualifier("fixedDiceFactory") DiceShakerFactory diceShakerFactory,
      @Qualifier("exactEndRule") EndRule endRule,
      @Qualifier("strictHitRule") HitRule hitRule) {
    this.boardFactory = boardFactory;
    this.diceShakerFactory = diceShakerFactory;
    this.endRule = endRule;
    this.hitRule = hitRule;
  }

  @Override
  public Game createGame() {
    List<Player> players =
        List.of(new Player(PlayerColour.BLUE, 25), new Player(PlayerColour.RED, 1));
    return new Game(
        boardFactory.createBoard(), players, diceShakerFactory.create(), endRule, hitRule);
  }
}
