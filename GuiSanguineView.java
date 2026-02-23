package sanguine.view;

/**
 * A graphical view for a game of Sanguine.
 * Enables visual selection of cells and cards.
 * Can be subscribed to a card listener to post messages about user input.
 */
public interface GuiSanguineView {
  /**
   * Refreshes the gui view, making any changes to the state visible.
   */
  void refresh();

  /**
   * Makes the gui visible for the first time.
   */
  void makeVisible();

  /**
   * Subscribes the view to a CardListener, posting user interaction messages to that listener.
   *
   * @param listener the listener to receive user card inputs
   */
  void subscribe(CardListener listener);

  /**
   * Visually shows a card in the user's hand as selected.
   *
   * @param handIndex the index of the hard in the user's hand to show as selected
   */
  void selectCard(int handIndex);

  /**
   * Visually shows a cell on the board as being selected.
   *
   * @param row the row of the cell to select
   * @param col the column of the cell to select
   */
  void selectCell(int row, int col);

  /**
   * Shows a message in a box on the screen.
   *
   * @param message the string to display as the message
   */
  void showMessage(String message);

  /**
   * Sets the title for the game on the top.
   *
   * @param title is the message it displays
   */
  void setTitle(String title);
}
