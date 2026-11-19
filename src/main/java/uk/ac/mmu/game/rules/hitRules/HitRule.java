package uk.ac.mmu.game.rules.hitRules;

public interface HitRule {
  boolean hitRule(int newPosition, int otherPlayerPosition);
}
