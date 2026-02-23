package sanguine.controller;

import sanguine.model.Player;
import sanguine.model.SanguineModel;
import sanguine.strategies.SanguineMove;
import sanguine.view.CardListener;

/**
 * Separate interface in where the Player picks one of the two strtegies that we did
 * in the strategies package.
 */

public interface GamePlayer {

  /**
   * This method allows the player or AI to play using a strategy.
   *
   * @param model is the model we are using
   */
  void play(SanguineModel model);

  /**
   * Handles which player is using the strategy.
   *
   * @return the player
   */
  Player getPlayer();

  /**
   * Subscribes a listener for what the player does.
   *
   * @param listener is the listener triggered when the action happens.
   */
  void subscribe(CardListener listener);
}
