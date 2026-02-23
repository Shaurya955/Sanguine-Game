package sanguine.model;

import java.util.List;

/**
 * Represents a card for the game of sanguine.
 * Tracks the name, pawn cost, value, and influence grid of a card.
 */
public interface SanguineCard {


  /**
   * Gets the color of the card.
   *
   * @return the player color that owns the card
   */
  Player getColor();

  /**
   * Gets the name of the monster in the card.
   *
   * @return name of the card
   */
  String getName();

  /**
   * Gets the pawn cost.
   *
   * @return pawn cost of the card (1-3)
   */
  int getPawnCost();

  /**
   * Gets the card value (number of points).
   *
   * @return card value
   */
  int getValue();

  /**
   * Gets the current card's influence grid.
   *
   * @return card influence grid
   */
  List<List<Boolean>> getGrid();
}
