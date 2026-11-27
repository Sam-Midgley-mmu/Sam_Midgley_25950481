package uk.ac.mmu.game.game.factories;

import java.util.List;
import uk.ac.mmu.game.board.Board;
import uk.ac.mmu.game.board.BoardFactory;
import uk.ac.mmu.game.dice.factories.DiceShakerFactory;
import uk.ac.mmu.game.game.Game;
import uk.ac.mmu.game.player.Player;
import uk.ac.mmu.game.player.PlayerFactory;
import uk.ac.mmu.game.rules.endRules.EndRule;
import uk.ac.mmu.game.rules.hitRules.HitRule;

public class SingleDieGameFactory implements GameFactory {
    private final BoardFactory boardFactory;
    private final DiceShakerFactory diceShakerFactory;
    private final EndRule endRule;
    private final HitRule hitRule;

    public SingleDieGameFactory(
            BoardFactory boardFactory,
            DiceShakerFactory diceShakerFactory,
            EndRule endRule,
            HitRule hitRule) {
        this.boardFactory = boardFactory;
        this.diceShakerFactory = diceShakerFactory;
        this.endRule = endRule;
        this.hitRule = hitRule;
    }

    @Override
    public Game createGame() {
        Board board = boardFactory.createBoard();
        List<Player> players =
                List.of(PlayerFactory.createBluePlayer(25), PlayerFactory.createRedPlayer());
        return new Game(board, players, diceShakerFactory.create(), endRule, hitRule);
    }
}
