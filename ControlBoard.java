package sanguine.strategies;

import java.util.List;
import sanguine.model.Player;
import sanguine.model.ReadOnlySanguineModel;
import sanguine.model.SanguineCard;
import sanguine.model.SanguineModel;

/**
 * This strategy chooses the first card and location that can be played on and plays the card there.
 */
public class ControlBoard implements SanguineStrategy {
  private int calculateCellsGained(ReadOnlySanguineModel model, int row, int col,
                                   SanguineCard card) {
    int cellsGained = 0;
    List<List<Boolean>> grid = card.getGrid();
    for (int gridRow = 0; gridRow < grid.size(); gridRow++) {
      for (int gridCol = 0; gridCol < grid.get(gridRow).size(); gridCol++) {
        if (!grid.get(gridRow).get(gridCol)) {  // if no influence
          continue;
        }
        int boardRow = gridRow + row - 2;
        int boardCol = gridCol + col - 2;
        if (boardRow < 0
            || boardRow >= model.getRows()
            || boardCol < 0
            || boardCol >= model.getCols()) {
          continue;
        }
        if (model.getCard(boardRow, boardCol) == null
            && model.getPawnColor(boardRow, boardCol) != card.getColor()) {
          cellsGained++;
        }
      }
    }
    return cellsGained;
  }

  @Override
  public SanguineMove chooseMove(ReadOnlySanguineModel model, Player player) {
    int mostCellsOwned = -1;
    SanguineMove bestMove = new SanguineMove();
    boolean isBlue = player == Player.BLUE;
    List<SanguineCard> hand = model.getHand();
    for (int row = 0; row < model.getRows(); row++) {
      for (int col = (isBlue ? model.getCols() - 1 : 0);
           isBlue ? (col >= 0) : (col < model.getCols());
           col += isBlue ? -1 : 1) {
        int cellPawns = model.getPawns(row, col);
        Player cellColor = model.getPawnColor(row, col);
        for (int i = 0; i < hand.size(); i++) {
          SanguineCard card = hand.get(i);
          int cardCost = card.getPawnCost();
          if (cardCost <= cellPawns && cellColor == player) {
            int gainedCells = calculateCellsGained(model, row, col, card);
            if (gainedCells > mostCellsOwned) {
              mostCellsOwned = gainedCells;
              bestMove = new SanguineMove(row, col, i);
            }
          }
        }
      }
    }
    return bestMove;
  }
}
