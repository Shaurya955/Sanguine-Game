package sanguine;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static sanguine.TestHelpers.createTestInfluenceGrid;
import static sanguine.TestHelpers.getValidDeck;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import sanguine.model.BasicSanguineBoard;
import sanguine.model.BasicSanguineCard;
import sanguine.model.BasicSanguineModel;
import sanguine.model.Player;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineCard;
import sanguine.model.SanguineModel;
import sanguine.view.SanguineTextualView;
import sanguine.view.SanguineView;

/**
 * Tests for the textual view for Sanguine to see if it displays appropriate outputs
 * within the console.
 */
public class SanguineTextualViewTests {
  @Test
  public void testNullAndDisplayHand() {
    List<SanguineCard> redDeck = getValidDeck(3, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(3, Player.BLUE);
    Appendable out = new StringBuilder();
    SanguineView view = new SanguineTextualView(out);

    view.displayHand(redDeck);
    String expectedOutput = "[Test0 1 1, Test1 1 1, Test2 1 1]\n";
    assertEquals(expectedOutput, out.toString());

    view.displayHand(blueDeck);
    String blueExpectedOutput = """
        [Test0 1 1, Test1 1 1, Test2 1 1]
        [Test0 1 1, Test1 1 1, Test2 1 1]
        """;
    assertEquals(blueExpectedOutput, out.toString());

    assertThrows(IllegalArgumentException.class, () -> new SanguineTextualView(null));
  }

  @Test
  public void testDisplay() {


    SanguineBoard board = new BasicSanguineBoard(3, 5);
    Map<Player, List<Integer>> playerScores = new HashMap<>();
    playerScores.put(Player.RED, List.of(0, 0, 0));
    playerScores.put(Player.BLUE, List.of(0, 0, 0));
    Appendable out = new StringBuilder();
    SanguineView view = new SanguineTextualView(out);
    view.display(board, playerScores);
    String expectedOutput = """
        0 1___1 0
        0 1___1 0
        0 1___1 0
        """;
    assertEquals(expectedOutput, out.toString());
    SanguineCard card = new BasicSanguineCard("Test", 1, 1, createTestInfluenceGrid(),
        Player.RED);
    board.addCard(card, 0, 0);
    playerScores.put(Player.RED, List.of(1, 0, 0));
    view.display(board, playerScores);

    String redExpectedOutput = """
        0 1___1 0
        0 1___1 0
        0 1___1 0
        1 R___1 0
        0 1___1 0
        0 1___1 0
        """;
    assertEquals(redExpectedOutput, out.toString());
  }

  @Test
  public void testDisplayWithLargerBoard() {

    SanguineBoard board = new BasicSanguineBoard(10, 9);
    Map<Player, List<Integer>> playerScores = new HashMap<>();
    playerScores.put(Player.RED, List.of(0, 0, 0, 0, 0, 0, 0, 0, 0, 0));
    playerScores.put(Player.BLUE, List.of(0, 0, 0, 0, 0, 0, 0, 0, 0, 0));
    Appendable out = new StringBuilder();
    SanguineView view = new SanguineTextualView(out);
    view.display(board, playerScores);
    String expectedOutput = """
        0 1_______1 0
        0 1_______1 0
        0 1_______1 0
        0 1_______1 0
        0 1_______1 0
        0 1_______1 0
        0 1_______1 0
        0 1_______1 0
        0 1_______1 0
        0 1_______1 0
        """;
    assertEquals(expectedOutput, out.toString());
    SanguineCard card = new BasicSanguineCard("Test", 1, 1, createTestInfluenceGrid(),
        Player.RED);
    board.addCard(card, 0, 0);
    playerScores.put(Player.RED, List.of(1, 0, 0, 0, 0, 0, 0, 0, 0, 0));
    view.display(board, playerScores);

    String redExpectedOutput =
        """
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            1 R_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            0 1_______1 0
            """;
    assertEquals(redExpectedOutput, out.toString());
  }


}
