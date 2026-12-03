package uk.ac.mmu.game.board;

import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class WormholeBoardFactory implements BoardFactory{
    @Override
    public Board createBoard() {
        return new Board(5, 5, Map.of(19,14));
    }
}
