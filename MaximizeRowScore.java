package sanguine.strategies;

import java.util.List;
import java.util.Map;
import sanguine.model.Player;
import sanguine.model.ReadOnlySanguineModel;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineCard;

/**
 * A strategy that returns a move to have the current player to win a particular row by making their
 * row-score higher than the opponent's row-score.
 * Rows are visited from top-down.
 * If the current player has a lower or equal row-score than their opponent on that row,
 * this strategy chooses the first card and location option that increases their row-score to be
 * greater than the opponent's row-score.
 * If there is no play that would make the current player's row-score greater than the opponent's,
 * move on to the next row.
 * If after visiting all rows, there is still no move to make, the player will pass.
 */
public class MaximizeRowScore implements SanguineStrategy {
  @Override
  public SanguineMove chooseMove(ReadOnlySanguineModel model, Player player) {
    boolean isBlue = player == Player.BLUE;
    List<SanguineCard> hand = model.getHand();
    Map<Player, List<Integer>> playerScores = model.getPlayerScores();
    for (int row = 0; row < model.getRows(); row++) {
      int myScore = playerScores.get(player).get(row);
      int oppScore = playerScores.get(player.playerOpponent()).get(row);
      if (myScore > oppScore) {
        continue;
      }
      for (int col = (isBlue ? model.getCols() - 1 : 0);
           isBlue ? (col >= 0) : (col < model.getCols());
           col += isBlue ? -1 : 1) {
        for (int handIndex = 0; handIndex < hand.size(); handIndex++) {
          SanguineCard card = hand.get(handIndex);
          int cardCost = card.getPawnCost();
          if (cardCost <= model.getPawns(row, col) && model.getPawnColor(row, col) == player) {
            if (myScore + card.getValue() > oppScore) {
              return new SanguineMove(row, col, handIndex);
            }
          }
        }
      }
    }
    return new SanguineMove();
  }
}
