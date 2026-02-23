package sanguine.model;


/**
 * Based on the model status, this interface can check whether it is blue or reds turn
 * and has them play. Also has makes sure both players are aware of the game being over
 */
public interface ModelMoveListener {

  /**
   * Whose player turn it is.
   *
   * @param player whose turn it
   */
  void playerTurn(Player player);


  /**
   * Handles which player turn it is and has them play(regardless of whether it is human or machine.
   */
  void playMove();

  /**
   * With this, the controller will be able to tell that the game is done in both windows.
   */
  void handleGameOver();
}
