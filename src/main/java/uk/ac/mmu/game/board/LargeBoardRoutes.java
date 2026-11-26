package uk.ac.mmu.game.board;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Component;
import uk.ac.mmu.game.player.PlayerColour;

@Component
public class LargeBoardRoutes {

    private static final int ROWS = 6;
    private static final int COLUMNS = 6;
    private static final int SQUARES = ROWS * COLUMNS;

    private final Map<PlayerColour, List<Integer>> routes;

    public LargeBoardRoutes() {
        Map<PlayerColour, List<Integer>> built =
                Map.of(
                        PlayerColour.RED,
                        grid(false, false),
                        PlayerColour.BLUE,
                        grid(true, false),
                        PlayerColour.YELLOW,
                        grid(true, true),
                        PlayerColour.GREEN,
                        grid(false, true));

        validate(PlayerColour.RED, built.get(PlayerColour.RED), 1, 36);
        validate(PlayerColour.BLUE, built.get(PlayerColour.BLUE), 31, 6);
        validate(PlayerColour.YELLOW, built.get(PlayerColour.YELLOW), 36, 1);
        validate(PlayerColour.GREEN, built.get(PlayerColour.GREEN), 6, 31);

        this.routes = built;
    }

    public Map<PlayerColour, List<Integer>> routes() {
        return routes;
    }

    private static List<Integer> grid(boolean reverseRows, boolean reverseColumns) {
        List<Integer> route = new ArrayList<>(SQUARES);
        for (int row = 0; row < ROWS; row++) {
            int r = reverseRows ? ROWS - 1 - row : row;
            for (int col = 0; col < COLUMNS; col++) {
                int c = reverseColumns ? COLUMNS - 1 - col : col;
                route.add(r * COLUMNS + c + 1);
            }
        }
        return List.copyOf(route);
    }

    static void validate(PlayerColour colour, List<Integer> route, int home, int end) {
        if (route == null || route.size() != SQUARES) {
            throw new IllegalStateException(colour + " route must have " + SQUARES + " squares");
        }
        if (route.get(0) != home) {
            throw new IllegalStateException(colour + " route must start at " + home);
        }
        if (route.get(route.size() - 1) != end) {
            throw new IllegalStateException(colour + " route must end at " + end);
        }
        Set<Integer> unique = new HashSet<>(route);
        if (unique.size() != SQUARES) {
            throw new IllegalStateException(colour + " route contains duplicate squares");
        }
        for (int square = 1; square <= SQUARES; square++) {
            if (!unique.contains(square)) {
                throw new IllegalStateException(colour + " route is missing square " + square);
            }
        }
    }
}
