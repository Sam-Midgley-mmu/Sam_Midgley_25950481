package uk.ac.mmu.game.dice.factories;

import java.util.List;
import uk.ac.mmu.game.dice.DiceShaker;

public class FixedDiceFactory implements DiceShakerFactory {

  private final List<Integer> rolls;

  public FixedDiceFactory(List<Integer> rolls) {
    if (rolls == null || rolls.isEmpty()) {
      throw new IllegalArgumentException("A fixed dice needs at least one roll");
    }
    this.rolls = List.copyOf(rolls);
  }

  @Override
  public DiceShaker create() {
    return new DiceShaker() {
      private int next = 0;

      @Override
      public int roll() {
        int roll = rolls.get(next);
        next = (next + 1) % rolls.size();
        return roll;
      }
    };
  }
}
