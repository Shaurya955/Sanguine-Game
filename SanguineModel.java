package sanguine.model;

import java.util.List;
import java.util.Map;


/**
 * A model for the game of Sanguine.
 * This handles the possible actions and procedures that the game will need
 * to handle during while it is being played.
 */
public interface SanguineModel extends ReadOnlySanguineModel {

  /**
   * Start a game of Sanguine.
   *
   * @param redDeck       deck for the red player to draw from
   * @param blueDeck      deck for the blue player to draw from
   * @param numCardsDealt number of cards initially dealt to each player
   * @param shuffle       whether to shuffle each players' deck or not
   * @throws IllegalArgumentException if parameters to start the game are invalid
   */
  void startGame(List<SanguineCard> redDeck, List<SanguineCard> blueDeck, int numCardsDealt,
                 boolean shuffle) throws IllegalArgumentException;

  /**
   * Places a card on the board.
   *
   * @param cardIndex index of the card in the current players hand to place
   * @param row       row (Y) on the board to place the card
   * @param col       column (X) on the board to place the card
   */
  void placeCard(int cardIndex, int row, int col) throws IllegalArgumentException;

  /**
   * Draws a card from your pile and adds it to your hand.
   */
  void drawCard();

  /**
   * Passes the current players turn, to avoid them needing to place a card.
   */
  void passTurn();
}
