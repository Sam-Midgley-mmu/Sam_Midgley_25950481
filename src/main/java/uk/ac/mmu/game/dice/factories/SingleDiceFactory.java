package uk.ac.mmu.game.dice.factories;

import org.springframework.stereotype.Component;
import uk.ac.mmu.game.dice.DiceShaker;
import uk.ac.mmu.game.dice.RandomSingleDiceShaker;

@Component
public class SingleDiceFactory implements DiceShakerFactory {
  public DiceShaker create() {
    return new RandomSingleDiceShaker();
  }
}
