package sanguine.controller;

import sanguine.model.Player;
import sanguine.model.ReadOnlySanguineModel;
import sanguine.strategies.SanguineMove;
import sanguine.strategies.SanguineStrategy;


/**
 * This Mock strategy is mainly handled to design a case in where the machine player passes
 * In which case, it returns a new SanguineMove.
 */
public class MockStrategyPass implements SanguineStrategy {
  @Override
  public SanguineMove chooseMove(ReadOnlySanguineModel model, Player player) {
    return new SanguineMove();
  }
}
