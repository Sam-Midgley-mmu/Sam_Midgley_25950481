package uk.ac.mmu.game.rules.hitRules;

import org.springframework.stereotype.Component;

@Component
public class StrictHitRule implements HitRule {
  public boolean hitRule(int newPosition, int otherPlayerPosition) {
    return newPosition == otherPlayerPosition;
  }
}
