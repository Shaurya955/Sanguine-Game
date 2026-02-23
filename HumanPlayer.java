package sanguine.controller;

import java.util.ArrayList;
import java.util.List;
import sanguine.model.Player;
import sanguine.model.SanguineModel;
import sanguine.strategies.SanguineMove;
import sanguine.strategies.SanguineStrategy;
import sanguine.view.CardListener;

/**
 * Human player implementation in where it performs based on
 * clicks(does not take in any strategies).
 */
public class HumanPlayer implements GamePlayer {
  private final Player player;
  private List<CardListener> subscribers;
  private SanguineModel model;

  /**
   * This constructor establishes which player and model they pick.
   *
   * @param player Blue or Red.
   * @param model  is the model it takes in
   */
  public HumanPlayer(Player player, SanguineModel model) {
    this.player = player;
    this.model = model;
    this.subscribers = new ArrayList<>();
  }

  @Override
  public void play(SanguineModel model) {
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
