package uk.ac.mmu.game.board;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;
import uk.ac.mmu.game.player.PlayerColour;

@Component
public class LargeBoardRoutes {

  private static final int ROWS = 6;
  private static final int COLUMNS = 6;
  private static final int SQUARES = ROWS * COLUMNS;

  private final Map<PlayerColour, List<Integer>> routes;

  public LargeBoardRoutes() {
    this.routes =
        Map.of(
            PlayerColour.RED,
            grid(false, false),
            PlayerColour.BLUE,
            grid(true, false),
            PlayerColour.YELLOW,
            grid(true, true),
            PlayerColour.GREEN,
            grid(false, true));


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

  public Map<PlayerColour, List<Integer>> routes() {
    return routes;
  }
}
