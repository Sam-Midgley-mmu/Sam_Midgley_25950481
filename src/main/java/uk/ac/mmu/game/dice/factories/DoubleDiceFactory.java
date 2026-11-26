package uk.ac.mmu.game.dice.factories;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import uk.ac.mmu.game.dice.DiceShaker;
import uk.ac.mmu.game.dice.RandomSingleDiceShaker;
import uk.ac.mmu.game.dice.decorators.ExtraDieDecorator;

@Primary
@Component
public class DoubleDiceFactory implements DiceShakerFactory {
  public DiceShaker create() {
    return new ExtraDieDecorator(new RandomSingleDiceShaker());
  }
}
