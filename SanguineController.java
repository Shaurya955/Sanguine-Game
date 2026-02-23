package sanguine.controller;


import java.util.List;
import sanguine.model.SanguineCard;
import sanguine.model.SanguineModel;

/**
 * Controller to manage a game of Sanguine.
 * It takes commands from the user and determines which methods to execute for the view
 */
public interface SanguineController {
  /**
   * Executes a single game of Sanguine given a Sanguine Model. When the game is over,
   * the playGame method ends.
   *
   * @param model a non-null Sanguine Model
   * @param redDeck is the deck of the red player
   * @param blueDeck is the deck of the blue player
   * @param numCardsDealt is the number of cards the player starts with
   * @param shuffle is the boolean on whether the deck is mixed up or not
   */
  void playGame(SanguineModel model, List<SanguineCard> redDeck, List<SanguineCard> blueDeck,
                int numCardsDealt, boolean shuffle);
}
