package sanguine.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static sanguine.TestHelpers.createTestInfluenceGrid;
import static sanguine.TestHelpers.getValidDeck;

import java.util.List;
import java.util.Map;
import org.junit.Test;

/**
 * Tests the basic Sanguine model.
 */
public class BasicSanguineModelTests {
  @Test
  public void testStartGame() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    List<SanguineCard> redDeck = getValidDeck(13, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    // ensure you can have 2 of the same card in a deck
    SanguineCard card = new BasicSanguineCard("TestCard", 1, 1,
        createTestInfluenceGrid(), Player.RED);
    redDeck.add(card);
    redDeck.add(card);

    model.startGame(redDeck, blueDeck, 5, false);
  }

  @Test
  public void testInvalidStartGame() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    // Blue deck is null
    assertThrows(IllegalArgumentException.class, () -> {
      List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
      model.startGame(redDeck, null, 5, false);
    });
    // Red deck is null
    assertThrows(IllegalArgumentException.class, () -> {
      List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);
      model.startGame(null, blueDeck, 5, false);
    });
    // Blue deck wrong size
    assertThrows(IllegalArgumentException.class, () -> {
      List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
      List<SanguineCard> blueDeck = getValidDeck(14, Player.BLUE);
      model.startGame(redDeck, blueDeck, 5, false);
    });
    // Red deck wrong size
    assertThrows(IllegalArgumentException.class, () -> {
      List<SanguineCard> redDeck = getValidDeck(14, Player.RED);
      List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);
      model.startGame(redDeck, blueDeck, 5, false);
    });
    // numCardsDealt > expectedNumCards / 3 = 15/3 = 5
    assertThrows(IllegalArgumentException.class, () -> {
      List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
      List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);
      model.startGame(redDeck, blueDeck, 6, false);
    });

    // Test over 2 of the same card in deck
    assertThrows(IllegalArgumentException.class, () -> {
      List<SanguineCard> redDeck = getValidDeck(12, Player.RED);

      SanguineCard card = new BasicSanguineCard("TestCard", 1, 1,
          createTestInfluenceGrid(), Player.RED);
      redDeck.add(card);
      redDeck.add(card);
      redDeck.add(card);

      List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

      model.startGame(redDeck, blueDeck, 5, false);
    });

    // Start game twice
    assertThrows(IllegalStateException.class, () -> {
      List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
      List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);
      model.startGame(redDeck, blueDeck, 5, false);
      model.startGame(redDeck, blueDeck, 5, false);
    });
  }

  @Test
  public void testInvalidPlaceCard() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    assertThrows(IllegalStateException.class, () -> model.placeCard(1, 1, 1));

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    model.startGame(redDeck, blueDeck, 5, false);

    // Invalid draw pile index
    assertThrows(IllegalArgumentException.class, () -> model.placeCard(5, 1, 1));
    assertThrows(IllegalArgumentException.class, () -> model.placeCard(-1, 1, 1));

    assertThrows(IllegalArgumentException.class, () -> model.placeCard(1, -1, 1));

    assertThrows(IllegalArgumentException.class, () -> model.placeCard(1, 1, -1));

    assertThrows(IllegalArgumentException.class, () -> model.placeCard(1, 1, 5));

    assertThrows(IllegalArgumentException.class, () -> model.placeCard(1, 3, 1));
  }

  @Test
  public void testGetHand() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    assertThrows(IllegalStateException.class, model::getHand);

    model.startGame(redDeck, blueDeck, 5, false);

    List<SanguineCard> expectedHand = redDeck.subList(0, 5);
    assertEquals(expectedHand, model.getHand());

    model.passTurn();

    expectedHand = blueDeck.subList(0, 5);
    assertEquals(expectedHand, model.getHand());
  }

  @Test
  public void testPlaceCard() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);
    model.startGame(redDeck, blueDeck, 5, false);

    List<SanguineCard> oldHand = model.getHand();
    assertEquals(oldHand, model.getHand());

    // place for red
    model.placeCard(1, 1, 0);
    // place for blue
    model.placeCard(2, 1, 4);

    SanguineCard expectedCard = oldHand.remove(1);

    assertEquals(oldHand.size(), model.getHand().size());

    assertEquals(oldHand, model.getHand());

    assertEquals(expectedCard, model.getBoardCopy().getCard(1, 0));
  }

  @Test
  public void testDrawCard() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    assertThrows(IllegalStateException.class, model::drawCard);

    model.startGame(redDeck, blueDeck, 5, false);

    List<SanguineCard> expectedHand = redDeck.subList(0, 5);
    assertEquals(expectedHand, model.getHand());

    model.drawCard();
    expectedHand = redDeck.subList(0, 6);
    assertEquals(expectedHand, model.getHand());
  }

  @Test
  public void testGetWinner() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    assertThrows(IllegalStateException.class, model::getWinner);

    model.startGame(redDeck, blueDeck, 5, false);

    // 0-0, no winner
    assertNull(model.getWinner());

    // red +1 point, red winner
    model.placeCard(1, 1, 0);
    assertEquals(Player.RED, model.getWinner());

    // blue +1 point, tie game
    model.placeCard(1, 1, 4);
    assertNull(model.getWinner());
  }

  @Test
  public void testGetPlayerScores() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    assertThrows(IllegalStateException.class, model::getPlayerScores);

    model.startGame(redDeck, blueDeck, 5, false);

    // 0-0
    Map<Player, List<Integer>> playerScores = model.getPlayerScores();
    assertEquals(List.of(0, 0, 0), playerScores.get(Player.RED));
    assertEquals(List.of(0, 0, 0), playerScores.get(Player.BLUE));

    // red +1 point in row 2
    model.placeCard(1, 1, 0);
    playerScores = model.getPlayerScores();
    assertEquals(List.of(0, 1, 0), playerScores.get(Player.RED));
    assertEquals(List.of(0, 0, 0), playerScores.get(Player.BLUE));

    // blue +1 point in row 1
    model.placeCard(1, 0, 4);
    playerScores = model.getPlayerScores();
    assertEquals(List.of(0, 1, 0), playerScores.get(Player.RED));
    assertEquals(List.of(1, 0, 0), playerScores.get(Player.BLUE));
  }

  @Test
  public void testGetTotalScores() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    assertThrows(IllegalStateException.class, model::getPlayerScores);

    model.startGame(redDeck, blueDeck, 5, false);

    // 0-0
    Map<Player, Integer> totalScores = model.getTotalScores();
    assertEquals(0, (int) totalScores.get(Player.RED));
    assertEquals(0, (int) totalScores.get(Player.BLUE));

    // red +1 point in row 2
    model.placeCard(1, 1, 0);
    totalScores = model.getTotalScores();
    assertEquals(1, (int) totalScores.get(Player.RED));
    assertEquals(0, (int) totalScores.get(Player.BLUE));

    // blue +1 point in row 1
    model.placeCard(1, 0, 4);
    totalScores = model.getTotalScores();
    assertEquals(1, (int) totalScores.get(Player.RED));
    assertEquals(1, (int) totalScores.get(Player.BLUE));
  }

  @Test
  public void testGetRows() {
    SanguineModel model = new BasicSanguineModel(3, 5);

    assertEquals(3, model.getRows());
  }

  @Test
  public void testGetCols() {
    SanguineModel model = new BasicSanguineModel(3, 5);

    assertEquals(5, model.getCols());
  }

  @Test
  public void testPassTurn() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    assertThrows(IllegalStateException.class, model::passTurn);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);
    model.startGame(redDeck, blueDeck, 5, false);

    assertEquals(Player.RED, model.getCurrentPlayer());

    model.passTurn();
    assertEquals(Player.BLUE, model.getCurrentPlayer());
  }

  @Test
  public void testIsGameOver() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    assertThrows(IllegalStateException.class, model::isGameOver);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);
    model.startGame(redDeck, blueDeck, 5, false);

    assertFalse(model.isGameOver());

    model.passTurn();
    model.passTurn();

    // after 2 consecutive passes, game should be over
    assertTrue(model.isGameOver());
  }

  @Test
  public void testGetCurrentPlayer() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    assertThrows(IllegalStateException.class, model::getCurrentPlayer);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);
    model.startGame(redDeck, blueDeck, 5, false);

    assertEquals(Player.RED, model.getCurrentPlayer());
  }

  @Test
  public void testGetBoardCopy() {
    SanguineModel model = new BasicSanguineModel(3, 5);
    SanguineBoard expectedBoard = new BasicSanguineBoard(3, 5);

    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 5; j++) {
        assertEquals(expectedBoard.getCard(i, j), model.getCard(i, j));
        assertEquals(expectedBoard.getPawns(i, j), model.getPawns(i, j));
      }
    }
  }
}
