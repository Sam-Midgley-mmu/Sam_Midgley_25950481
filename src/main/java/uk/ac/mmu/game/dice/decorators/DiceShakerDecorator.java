package uk.ac.mmu.game.dice.decorators;

import uk.ac.mmu.game.dice.DiceShaker;

public abstract class DiceShakerDecorator implements DiceShaker {

    protected final DiceShaker shaker;

    public DiceShakerDecorator(DiceShaker shaker) {
        this.shaker = shaker;
    }
}
