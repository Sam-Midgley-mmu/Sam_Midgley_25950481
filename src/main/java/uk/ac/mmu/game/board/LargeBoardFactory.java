package uk.ac.mmu.game.board;

import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class LargeBoardFactory implements BoardFactory {
    private final LargeBoardRoutes routes;

    public LargeBoardFactory(LargeBoardRoutes routes) {
        this.routes = routes;
    }

    @Override
    public Board createBoard() {
        return new Board(6, 6, Map.of(), 36, 1, routes.routes());
    }
}
