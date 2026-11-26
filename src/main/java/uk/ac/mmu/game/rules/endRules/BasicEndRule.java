package uk.ac.mmu.game.rules.endRules;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class BasicEndRule implements EndRule {

  @Override
  public int apply(int currentPosition, int roll, int endPosition) {
    if (roll >= 0) {
      return Math.min(currentPosition + roll, endPosition);
    }

    return Math.max(currentPosition + roll, endPosition);
  }
}

/* TO DO - implement game end rule so that when either player reaches the end of the board (25 for red, 1 for blue),
The game ends and the player wins */
