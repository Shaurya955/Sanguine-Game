package sanguine.view;

/**
 * An event listener that has handlers for selecting cards, placing cards,
 * confirming placement, and passing a turn.
 * Allows for messages to be safely transmitted from the view to the model through the controller.
 */
public interface CardListener {
  /**
   * Called when a user selects a card from their hand on the view.
   *
   * @param handIndex the index of the card in the current player's hand to select
   */
  void handleSelectCard(int handIndex);

  /**
   * Called when a user selects a cell on the board.
   *
   * @param boardX the column index of the cell on the board to select
   * @param boardY the row index of the cell on the board to select
   */
  void handleSelectCell(int boardX, int boardY);

  /**
   * Called when a user confirms their selection and wishes to place a card on the board.
   */
  void handleConfirmPlace();

  /**
   * Called when a user wishes to pass their turn in the game.
   */
  void handlePassTurn();
}
