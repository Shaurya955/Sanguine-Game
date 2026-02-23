package sanguine.controller;

import java.util.ArrayList;
import java.util.List;
import sanguine.model.Player;
import sanguine.model.SanguineModel;
import sanguine.strategies.SanguineMove;
import sanguine.strategies.SanguineStrategy;
import sanguine.view.CardListener;


/**
 * If an AI player is playing, it uses strategies to make the proper moves.
 */

public class AiPlayer implements GamePlayer {
  private final Player player;
  private final SanguineStrategy strategy;
  private List<CardListener> subscribers;
  private SanguineModel model;

  /**
   * This constructor establishes which player and strategy they pick.
   *
   * @param player   Blue or Red.
   * @param strategy FillFirst or maximizeRowFirst
   * @param model is the model it takes in
   */
  public AiPlayer(Player player, SanguineStrategy strategy, SanguineModel model) {
    this.player = player;
    this.strategy = strategy;
    this.model = model;
    this.subscribers = new ArrayList<>();
  }

  @Override
  public void play(SanguineModel model) {
    //handles all the moves for the subscribers

    SanguineMove stratMove = strategy.chooseMove(model, this.player);
    // If no moves player passes
    if (stratMove.pass) {
      for (CardListener listener : subscribers) {
        listener.handlePassTurn();
      }
    } else {
      //publishes the events accordingly if the move is valid
      for (CardListener listener : subscribers) {
        listener.handleSelectCard(stratMove.handIndex);
      }
      for (CardListener listener : subscribers) {
        listener.handleSelectCell(stratMove.col, stratMove.row);
      }
      for (CardListener listener : subscribers) {
        listener.handleConfirmPlace();
      }
    }
  }

  @Override
  public Player getPlayer() {
    return this.player;
  }

  @Override
  public void subscribe(CardListener listener) {
    subscribers.add(listener);
  }
}
