package uk.ac.mmu.game.rules.endRules;

import org.springframework.stereotype.Component;

@Component
public class ExactEndRule implements EndRule {

  @Override
  public int apply(int currentPosition, int roll, int endPosition) {
    int newPosition = currentPosition + roll;

    if (roll >= 0 && newPosition > endPosition) {
      int overshoot = newPosition - endPosition;
      return endPosition - overshoot;
    }

    if (roll < 0 && newPosition < endPosition) {
      int overshoot = endPosition - newPosition;
      return endPosition + overshoot;
    }

    return newPosition;
  }
}
/*
This should bounce the player back by the amount they overshot the end position */
