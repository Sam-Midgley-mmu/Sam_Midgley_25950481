package uk.ac.mmu.game.rules.hitRules;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class BasicHitRule implements HitRule {

  public boolean hitRule(int newPosition, int otherPlayerPosition) {
    return false;
  }
}
