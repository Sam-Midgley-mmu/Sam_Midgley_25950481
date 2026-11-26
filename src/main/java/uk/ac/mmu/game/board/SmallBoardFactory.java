package uk.ac.mmu.game.board;

import java.util.Map;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class SmallBoardFactory implements BoardFactory {

  @Override
  public Board createBoard() {
    return new Board(5, 5, Map.of());
  }


}
