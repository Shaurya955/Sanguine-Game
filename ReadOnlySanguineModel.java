package sanguine.model;

import java.util.List;
import java.util.Map;


/**
 * A read-only model for the game of Sanguine.
 * This handles the possible actions and procedures that the game will need
 * to handle during while it is being played.
 */
public interface ReadOnlySanguineModel {

  /**
   * Calculates if the game is currently over.
   *
   * @return if the game is over
   */
  boolean isGameOver();

  /**
   * Gets the total number of rows on the board.
   *
   * @return number of rows
   */
  int getRows();

  /**
   * Gets the current player in the game.
   *
   * @return current player whose turn it is
   */
  Player getCurrentPlayer();

  /**
   * Gets the total number of columns on the board.
   *
   * @return number of columns
   */
  int getCols();

  /**
   * Gets the hand of the current player.
   *
   * @return copy of current player's hand
   */
  List<SanguineCard> getHand();

  /**
   * Gets the hand of any given player.
   *
   * @return copy of given player's hand
   */
  List<SanguineCard> getHand(Player player);

  /**
   * Gets the winning player, if there is one.
   *
   * @return the winning player; null for a tie or game not finished
   */
  Player getWinner();

  /**
   * Gets the row scores for all players.
   *
   * @return the total score for each row for each player
   */
  Map<Player, List<Integer>> getPlayerScores();

  /**
   * Gets the total resulting score for each player in the game.
   *
   * @return a combined final score for each player
   */
  Map<Player, Integer> getTotalScores();

  /**
   * Gets a copy of the models inner board.
   *
   * @return copy of the current board
   */
  SanguineBoard getBoardCopy();

  /**
   * Gets the number of pawns at the given position on the board.
   *
   * @param row the row (Y) of the board
   * @param col the column (X) of the board
   * @return number of pawns at the position row, col
   */
  int getPawns(int row, int col);

  /**
   * Gets the card at the given position on the board.
   *
   * @param row the row (Y) of the board
   * @param col the column (X) of the board
   * @return card at the position row, col
   */
  SanguineCard getCard(int row, int col);

  /**
   * Gets the color of the pawns at the given space.
   *
   * @param row of the board
   * @param col of the board
   * @return player who owns the pawns
   */
  Player getPawnColor(int row, int col);

  /**
   * Allows the controller to subcribe to player actions in this implementation.
   *
   * @param listener is the controller this method is passing in
   */
  void subscribe(ModelMoveListener listener);
}
