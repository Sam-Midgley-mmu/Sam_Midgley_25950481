package uk.ac.mmu.game.game.factories;

import uk.ac.mmu.game.board.Board;
import uk.ac.mmu.game.dice.DiceShaker;
import uk.ac.mmu.game.dice.factories.SingleDiceFactory;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.player.PlayerColour;
import uk.ac.mmu.game.rules.endRules.BasicEndRule;
import uk.ac.mmu.game.rules.endRules.EndRule;

import java.util.List;
import java.util.Map;

public class SingleDieGameFactory implements GameFactory {
    @Override
    public Game createGame() {
        Board board = new Board(5, 5, Map.of());

        List<Player> players = List.of(
                new Player(PlayerColour.BLUE, 1),
                new Player(PlayerColour.RED, 25)
        );

        DiceShaker dice =
                new SingleDiceFactory().create();

        EndRule endRule =
                new BasicEndRule();

        return new Game(board, players, dice, endRule);
    }
}

