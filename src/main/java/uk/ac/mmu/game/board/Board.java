package uk.ac.mmu.game.board;

import java.util.List;
import java.util.Map;
import uk.ac.mmu.game.player.PlayerColour;

public class Board {
    private final int rows;
    private final int cols;
    private final Map<Integer, Integer> wormholes;
    private final int endPositionForRed;
    private final int endPositionForBlue;
    private final Map<PlayerColour, List<Integer>> routes;

    public Board(int rows, int cols, Map<Integer, Integer> wormholes) {
        this(rows, cols, wormholes, rows * cols, 1);
    }

    public Board(
            int rows,
            int cols,
            Map<Integer, Integer> wormholes,
            int endPositionForRed,
            int endPositionForBlue) {
        this(rows, cols, wormholes, endPositionForRed, endPositionForBlue, Map.of());
    }

    public Board(
            int rows,
            int cols,
            Map<Integer, Integer> wormholes,
            int endPositionForRed,
            int endPositionForBlue,
            Map<PlayerColour, List<Integer>> routes) {
        this.rows = rows;
        this.cols = cols;
        this.wormholes = wormholes;
        this.endPositionForRed = endPositionForRed;
        this.endPositionForBlue = endPositionForBlue;
        this.routes = routes;
    }

    public int getEndPositionForRed() {
        return endPositionForRed;
    }

    public int getEndPositionForBlue() {
        return endPositionForBlue;
    }

    public int getEndPositionForGreen(){return 1;}
    public int getEndPositionForYellow(){return 1;}

    public List<Integer> getRoute(PlayerColour colour) {
        return routes.get(colour);
    }

    public boolean hasWormhole(int position) {
        return wormholes.containsKey(position);
    }

    public int teleport(int position) {
        return wormholes.get(position);
    }

    @Override
    public String toString() {
        return "Board{" + "rows=" + rows + ", cols=" + cols + '}';
    }
}