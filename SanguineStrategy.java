package sanguine.strategies;

import sanguine.model.Player;
import sanguine.model.ReadOnlySanguineModel;

/**
 * A computer strategy for the game of sanguine.
 */
public interface SanguineStrategy {
  /**
   * Calculates a valid move for the given player to make with the given game state.
   *
   * @param model the current game state passed in as a read-only model
   * @param player the player that is finding a move to make
   * @return a valid sanguine move that matches the strategy
   */
  SanguineMove chooseMove(ReadOnlySanguineModel model, Player player);
}
