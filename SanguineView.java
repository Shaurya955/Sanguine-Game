package sanguine.view;

import java.util.List;
import java.util.Map;
import sanguine.model.Player;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineCard;

/**
 * A view interface for the game of Sanguine.
 */
public interface SanguineView {
  /**
   * Displays a list of cards as a players hand.
   *
   * @param hand the list of cards to display as a hand
   */
  void displayHand(List<SanguineCard> hand);

  /**
   * Displays a Sanguine board with row-associated player scores.
   *
   * @param board current game board to display
   * @param playerScores score totals of each row for each player
   */
  void display(SanguineBoard board, Map<Player, List<Integer>> playerScores);
}
