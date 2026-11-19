package uk.ac.mmu.game.game.factories;

import uk.ac.mmu.game.board.Board;
import uk.ac.mmu.game.dice.factories.DoubleDiceFactory;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.player.PlayerColour;
import uk.ac.mmu.game.rules.endRules.ExactEndRule;

import java.util.List;
import java.util.Map;

public class ExactEndGameFactory implements GameFactory {

    @Override
    public Game createGame() {

        Board board = new Board(
                5,
                5,
                Map.of()
        );

        List<Player> players = List.of(
                new Player(PlayerColour.BLUE, 25),
                new Player(PlayerColour.RED, 1)
        );

        return new Game(
                board,
                players,
                new DoubleDiceFactory().create(),
                new ExactEndRule()
        );
    }
}
