package uk.ac.mmu.game.player;

public class Player {

    private final PlayerColour colour;
    private int position;

    public Player(PlayerColour colour, int startPosition) {
        this.colour = colour;
        this.position = startPosition;
    }

    public PlayerColour getColour() {
        return colour;
    }

    public int getPosition() {
        return position;
    }

    public void moveBy(int spaces) {
        position += spaces;
    }

    public void moveTo(int position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return colour + " on square " + position;
    }
}