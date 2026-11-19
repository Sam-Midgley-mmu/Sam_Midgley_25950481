package uk.ac.mmu.game.player;

public class PlayerFactory {

    public Player createRedPlayer() {
        return new Player(PlayerColour.RED, 1);
    }

    public Player createBluePlayer() {
        return new Player(PlayerColour.BLUE, 25);
    }

    public Player createGreenPlayer() {
        return new Player(PlayerColour.GREEN, 1);
    }

    public Player createYellowPlayer() {
        return new Player(PlayerColour.YELLOW, 1);
    }
}