package uk.ac.mmu.game.dice.factories;

import uk.ac.mmu.game.dice.DiceShaker;
import uk.ac.mmu.game.dice.RandomSingleDiceShaker;
import uk.ac.mmu.game.dice.decorators.ExtraDieDecorator;

public class DoubleDiceFactory implements DiceShakerFactory {
  public DiceShaker create() {
    return new ExtraDieDecorator(new RandomSingleDiceShaker());
  }
}
