package uk.ac.mmu.game.game;

import uk.ac.mmu.game.board.Board;
import uk.ac.mmu.game.dice.DiceShaker;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.player.PlayerColour;
import uk.ac.mmu.game.rules.endRules.EndRule;

import java.util.List;
import java.util.Objects;

public class Game {

    private final Board board;
    private final List<Player> players;
    private final DiceShaker diceShaker;
    private final EndRule endRule;

    public Game(
            Board board,
            List<Player> players,
            DiceShaker diceShaker,
            EndRule endRule) {

        this.board = board;
        this.players = players;
        this.diceShaker = diceShaker;
        this.endRule = endRule;

        if (this.players.isEmpty()) {
            throw new IllegalArgumentException("A game needs at least one player");
        }
    }

    public void play() {
        int currentPlayer = 0;

        while (true) {
            Player player = players.get(currentPlayer);
            int roll = diceShaker.roll();

            int before = player.getPosition();
            int endPosition = getEndPosition(player);
            int movement = getMovement(player, roll);

            int after = endRule.apply(
                    before,
                    movement,
                    endPosition);

            player.moveTo(after);

            System.out.printf(
                    "%s rolls %d: %d -> %d%n",
                    player.getColour(),
                    roll,
                    before,
                    after);

            if (after == endPosition) {
                System.out.println(player.getColour() + " wins!");
                return;
            }

            currentPlayer = (currentPlayer + 1) % players.size();
        }
    }

    private int getEndPosition(Player player) {
        if (player.getColour() == PlayerColour.RED) {
            return board.getEndPositionForRed();
        }

        if (player.getColour() == PlayerColour.BLUE) {
            return board.getEndPositionForBlue();
        }

        return board.getEndPositionForRed();
    }

    private int getMovement(Player player, int roll) {
        if (player.getColour() == PlayerColour.BLUE) {
            return -roll;
        }

        return roll;
    }
}