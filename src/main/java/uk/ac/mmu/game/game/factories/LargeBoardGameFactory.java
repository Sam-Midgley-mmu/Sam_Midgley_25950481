package uk.ac.mmu.game.game.factories;

import java.util.List;
import uk.ac.mmu.game.board.BoardFactory;
import uk.ac.mmu.game.dice.factories.DiceShakerFactory;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.player.PlayerColour;
import uk.ac.mmu.game.rules.endRules.EndRule;

public class LargeBoardGameFactory implements GameFactory {

    private final BoardFactory boardFactory;
    private final DiceShakerFactory diceShakerFactory;
    private final EndRule endRule;

    public LargeBoardGameFactory(
            BoardFactory boardFactory, DiceShakerFactory diceShakerFactory, EndRule endRule) {
        this.boardFactory = boardFactory;
        this.diceShakerFactory = diceShakerFactory;
        this.endRule = endRule;
    }

    @Override
    public Game createGame() {
        List<Player> players =
                List.of(
                        new Player(PlayerColour.RED, 1),
                        new Player(PlayerColour.BLUE, 31),
                        new Player(PlayerColour.YELLOW, 36),
                        new Player(PlayerColour.GREEN, 6));
        return new Game(boardFactory.createBoard(), players, diceShakerFactory.create(), endRule);
    }
}