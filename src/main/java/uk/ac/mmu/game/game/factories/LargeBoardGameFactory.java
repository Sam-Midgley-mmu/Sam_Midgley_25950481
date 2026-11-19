package uk.ac.mmu.game.game.factories;

import uk.ac.mmu.game.board.Board;
import uk.ac.mmu.game.dice.factories.DoubleDiceFactory;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.player.PlayerColour;
import uk.ac.mmu.game.rules.endRules.BasicEndRule;

import java.util.List;
import java.util.Map;

public class LargeBoardGameFactory implements GameFactory {

    @Override
    public Game createGame() {

        Board board = new Board(
                6,
                6,
                Map.of()
        );

        List<Player> players = List.of(
                new Player(PlayerColour.RED, 1),
                new Player(PlayerColour.BLUE, 31),
                new Player(PlayerColour.GREEN, 6),
                new Player(PlayerColour.YELLOW, 36)
        );

        return new Game(
                board,
                players,
                new DoubleDiceFactory().create(),
                new BasicEndRule()
        );
    }
}
