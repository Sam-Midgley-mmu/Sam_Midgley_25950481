package uk.ac.mmu.game.player;

public class PlayerFactory {

  public static Player createRedPlayer() {
    return new Player(PlayerColour.RED, 1);
  }

  public static Player createBluePlayer(int startPosition) {
    return new Player(PlayerColour.BLUE, startPosition);
  }

  public static Player createGreenPlayer() {
    return new Player(PlayerColour.GREEN, 6);
  }

  public static Player createYellowPlayer() {
    return new Player(PlayerColour.YELLOW, 36);
  }
}
