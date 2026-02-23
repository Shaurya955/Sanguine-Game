package sanguine.strategies;

import static org.junit.Assert.assertEquals;
import static sanguine.TestHelpers.createTestInfluenceGrid;
import static sanguine.TestHelpers.getEmpty3x5Board;

import java.util.List;
import org.junit.Test;
import sanguine.model.BasicSanguineBoard;
import sanguine.model.BasicSanguineCard;
import sanguine.model.Player;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineModel;

/**
 * Tests the FillFirst sanguine strategy, which just picks the first possible move.
 */
public class TestFillFirst {
  @Test
  public void testFillFirstGoesRowByRow() {
    TrackingSanguineModel mockModel = new TrackingSanguineModel();
    SanguineStrategy strategy = new FillFirst();
    SanguineMove move = strategy.chooseMove(mockModel, Player.RED);
    String expectedLog = """
        0, 0
        0, 1
        0, 2
        0, 3
        0, 4
        1, 0
        1, 1
        1, 2
        1, 3
        1, 4
        2, 0
        2, 1
        2, 2
        2, 3
        2, 4
        """;
    assertEquals(expectedLog, mockModel.getLog());
    assertEquals(new SanguineMove(), move);
  }

  @Test
  public void testBlueFillFirstGoesRowByRow() {
    TrackingSanguineModel mockModel = new TrackingSanguineModel(getEmpty3x5Board(), List.of(
        new BasicSanguineCard("test", 1, 2, createTestInfluenceGrid(),
            Player.BLUE)));
    SanguineStrategy strategy = new FillFirst();
    SanguineMove move = strategy.chooseMove(mockModel, Player.BLUE);
    String expectedLog = """
        0, 4
        0, 3
        0, 2
        0, 1
        0, 0
        1, 4
        1, 3
        1, 2
        1, 1
        1, 0
        2, 4
        2, 3
        2, 2
        2, 1
        2, 0
        """;
    assertEquals(expectedLog, mockModel.getLog());
    assertEquals(new SanguineMove(), move);
  }

  @Test
  public void testFillFirstStopsAtValidLocation() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore blue pawns
    board.setPawnsAt(0, 4, 1, Player.BLUE);
    // Should play a card here
    board.setPawnsAt(1, 3, 1, Player.RED);
    // Should not get to this pawn
    board.setPawnsAt(2, 2, 1, Player.RED);

    TrackingSanguineModel model = new TrackingSanguineModel(board, List.of(
        new BasicSanguineCard("test", 1, 2, createTestInfluenceGrid(),
            Player.RED)));
    SanguineStrategy strategy = new FillFirst();
    SanguineMove move = strategy.chooseMove(model, Player.RED);
    String expectedLog = """
        0, 0
        0, 1
        0, 2
        0, 3
        0, 4
        1, 0
        1, 1
        1, 2
        1, 3
        """;
    assertEquals(expectedLog, model.getLog());
    assertEquals(new SanguineMove(1, 3, 0), move);
  }

  @Test
  public void testFillFirstBlueReversedStopsAtValidLocation() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore blue pawns
    board.setPawnsAt(0, 4, 1, Player.RED);
    // Should play a card here
    board.setPawnsAt(1, 3, 1, Player.BLUE);
    // Should not get to this pawn (right to left for blue)
    board.setPawnsAt(1, 1, 1, Player.BLUE);
    // Should not get to this pawn (top to bottom)
    board.setPawnsAt(2, 2, 1, Player.BLUE);

    TrackingSanguineModel model = new TrackingSanguineModel(board, List.of(
        new BasicSanguineCard("test", 1, 2, createTestInfluenceGrid(),
            Player.BLUE)));
    SanguineStrategy strategy = new FillFirst();
    SanguineMove move = strategy.chooseMove(model, Player.BLUE);
    String expectedLog = """
        0, 4
        0, 3
        0, 2
        0, 1
        0, 0
        1, 4
        1, 3
        """;
    assertEquals(expectedLog, model.getLog());
    assertEquals(new SanguineMove(1, 3, 0), move);
  }
}
