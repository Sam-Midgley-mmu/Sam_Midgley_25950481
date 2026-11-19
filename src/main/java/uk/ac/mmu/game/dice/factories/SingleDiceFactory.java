package uk.ac.mmu.game.dice.factories;

import uk.ac.mmu.game.dice.DiceShaker;
import uk.ac.mmu.game.dice.RandomSingleDiceShaker;

public class SingleDiceFactory implements DiceShakerFactory {
    public DiceShaker create() {
        return new RandomSingleDiceShaker();
    }
}
