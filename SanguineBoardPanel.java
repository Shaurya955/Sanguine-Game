package sanguine.view;

/**
 * A panel to represent the board of a sanguine game.
 */
public interface SanguineBoardPanel {
  /**
   * Subscribes a listener to the board to receive messages from the user selecting cards.
   *
   * @param listener the listener to be triggered by user actions on the panel
   */
  void subscribe(CardListener listener);

  /**
   * Visibly marks the cell at the given coordinates as selected.
   *
   * @param row the row of the cell to select
   * @param col the column of the cell to select
   */
  void selectCell(int row, int col);
}
