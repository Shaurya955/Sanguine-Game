package sanguine.strategies;

import java.util.List;
import sanguine.model.Player;
import sanguine.model.ReadOnlySanguineModel;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineCard;

/**
 * This strategy chooses the first card and location that can be played on and plays the card there.
 */
public class FillFirst implements SanguineStrategy {
  @Override
  public SanguineMove chooseMove(ReadOnlySanguineModel model, Player player) {
    boolean isBlue = player == Player.BLUE;
    List<SanguineCard> hand = model.getHand();
    for (int row = 0; row < model.getRows(); row++) {
      for (int col = (isBlue ? model.getCols() - 1 : 0);
           isBlue ? (col >= 0) : (col < model.getCols());
           col += isBlue ? -1 : 1) {
        for (int i = 0; i < hand.size(); i++) {
          SanguineCard card = hand.get(i);
          int cardCost = card.getPawnCost();
          if (cardCost <= model.getPawns(row, col) && model.getPawnColor(row, col) == player) {
            return new SanguineMove(row, col, i);
          }
        }
      }
    }
    return new SanguineMove();
  }
}
