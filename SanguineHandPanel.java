package sanguine.view;

/**
 * This panel interface has the methods of subscribe
 * (which handles the process of clicking the card) and selectcard
 * which assigns proper position of the card.
 */
public interface SanguineHandPanel {

  /**
   * This method subscribes to the listener to receive messages from the user selecting cards
   * on the hand panel.
   *
   * @param listener is the listener to be triggered by user actions on the board.
   */
  void subscribe(CardListener listener);

  /**
   * Marks the card the user selects as an index.
   *
   * @param handIndex is the index of the card going from left to right on the panel
   */
  void selectCard(int handIndex);
}
