package sanguine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sanguine.model.BasicSanguineBoard;
import sanguine.model.BasicSanguineCard;
import sanguine.model.Player;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineCard;

/**
 * Common tests procedures are put into methods as many of these we reuse.
 */
public class TestHelpers {
  /**
   * Generates a basic influence grid for testing purposes.
   *
   * @return an influence grid with no influence
   */
  public static List<List<Boolean>> createTestInfluenceGrid() {
    List<List<Boolean>> result = new ArrayList<>();

    for (int i = 0; i < 5; i++) {
      result.add(new ArrayList<>(List.of(
          Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE
      )));
    }
    return result;
  }

  /**
   * Generates a basic influence grid for testing purposes.
   *
   * @return an influence grid with no influence
   */
  public static List<List<Boolean>> createFullTestInfluenceGrid() {
    List<List<Boolean>> result = createTestInfluenceGrid();
    result.get(4).set(0, true);
    result.get(4).set(2, true);
    result.get(4).set(4, true);
    result.get(0).set(0, true);
    result.get(0).set(2, true);
    result.get(0).set(4, true);
    return result;
  }

  /**
   * Generates a valid example deck for testing purposes.
   *
   * @param size the number of cards to be added to the deck
   * @param player the player for the deck to be attributed to
   * @return list of cards that make up the new deck
   */
  public static List<SanguineCard> getValidDeck(int size, Player player) {
    List<SanguineCard> cards = new ArrayList<>();
    for (int i = 0; i < size; i++) {
      SanguineCard card = new BasicSanguineCard("Test" + i, 1, 1,
          createTestInfluenceGrid(), player);
      cards.add(card);
    }
    return cards;
  }

  /**
   * Generates and empty 3x5 sanguine board.
   *
   * @return BasicSanguineBoard with no pawns or cards anywhere
   */
  public static SanguineBoard getEmpty3x5Board() {
    SanguineBoard board = new BasicSanguineBoard(3, 5);
    for (int row = 0; row < 3; row++) {
      for (int col = 0; col < 5; col++) {
        board.setPawnsAt(row, col, 0, null);
      }
    }
    return board;
  }

  /**
   * Gets a valid empty score map for a 3x5 grid.
   *
   * @return each player mapped to 0 score for each row
   */
  public static Map<Player, List<Integer>> getEmptyScoreMap() {
    Map<Player, List<Integer>> map = new HashMap<>();
    map.put(Player.RED, new ArrayList<>(List.of(0, 0, 0)));
    map.put(Player.BLUE, new ArrayList<>(List.of(0, 0, 0)));
    return map;
  }

  /**
   * Gets a valid test hand with a single 1 value 1 cost card for the given color.
   *
   * @param color the player for the card in the hand to be assigned to
   * @return hand list with 1 card element for testing
   */
  public static List<SanguineCard> getTestHand(Player color) {
    return List.of(
        new BasicSanguineCard("test", 1, 1, createTestInfluenceGrid(), color));
  }

  /**
   * Gets a valid test hand with multiple cards for the given color.
   *
   * @param color the player for the card in the hand to be assigned to
   * @return hand list with card elements for testing
   */
  public static List<SanguineCard> getFullTestHand(Player color) {
    return List.of(
        new BasicSanguineCard("test", 1, 1, createTestInfluenceGrid(), color),
        new BasicSanguineCard("test", 3, 2, createFullTestInfluenceGrid(),
            color),
        new BasicSanguineCard("test", 1, 4, createFullTestInfluenceGrid(),
            color),
        new BasicSanguineCard("test", 2, 2, createFullTestInfluenceGrid(),
            color));
  }
}
