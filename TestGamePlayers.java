package sanguine.controller;

import static org.junit.Assert.assertEquals;
import static sanguine.TestHelpers.getValidDeck;

import org.junit.Test;
import sanguine.TestHelpers;
import sanguine.model.BasicSanguineModel;
import sanguine.model.Player;
import sanguine.model.SanguineModel;
import sanguine.strategies.FillFirst;
import sanguine.view.CardListener;

/**
 * This tests the human and machine players to ensure not only they are returning the right
 * players, but also handling the cardListener methods properly(with the Machine Player).
 */

public class TestGamePlayers {


  @Test
  public void testHumanPlayer() {
    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer humanPlayer = new HumanPlayer(Player.RED, model);

    assertEquals(Player.RED, humanPlayer.getPlayer());

    GamePlayer humanPlayer2 = new HumanPlayer(Player.BLUE, model);

    assertEquals(Player.BLUE, humanPlayer2.getPlayer());
    // the human player does not need a play method

  }

  @Test
  public void testMachinePlayerPlay() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    GamePlayer machinePlayer = new AiPlayer(Player.RED, new FillFirst(), model);
    MockCardListener mockCardListener = new MockCardListener();

    machinePlayer.subscribe(mockCardListener);

    assertEquals(Player.RED, machinePlayer.getPlayer());
    assertEquals("", mockCardListener.getLog());

    model.startGame(getValidDeck(15, Player.RED), getValidDeck(15, Player.BLUE), 5,
        false);

    machinePlayer.play(model);

    assertEquals("""
        Selected Card 0
        Selected Cell at row: 0 col: 0
        Confirm Place
        """, mockCardListener.getLog());
  }

  @Test
  public void testMachinePlayerPass() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    GamePlayer machinePlayer = new AiPlayer(Player.RED, new MockStrategyPass(), model);
    MockCardListener mockCardListener = new MockCardListener();

    machinePlayer.subscribe(mockCardListener);

    assertEquals(Player.RED, machinePlayer.getPlayer());
    assertEquals("", mockCardListener.getLog());

    model.startGame(getValidDeck(15, Player.RED), getValidDeck(15, Player.BLUE), 5,
        false);

    machinePlayer.play(model);

    assertEquals("""
        Pass Turn
        """, mockCardListener.getLog());
  }
}
