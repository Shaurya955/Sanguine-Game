package sanguine.strategies;

import static org.junit.Assert.assertEquals;
import static sanguine.TestHelpers.createTestInfluenceGrid;
import static sanguine.TestHelpers.getEmpty3x5Board;
import static sanguine.TestHelpers.getEmptyScoreMap;
import static sanguine.TestHelpers.getTestHand;

import java.util.List;
import java.util.Map;
import org.junit.Test;
import sanguine.model.BasicSanguineCard;
import sanguine.model.Player;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineCard;

/**
 * Tests the MaximizeRowScore sanguine strategy, which picks the first move that wins a row.
 */
public class TestMaximizeRowScore {
  @Test
  public void testMaximizeRowScoreGoesRowByRowNoPawns() {
    TrackingSanguineModel mockModel = new TrackingSanguineModel(getEmpty3x5Board(),
        getTestHand(Player.RED));
    SanguineStrategy strategy = new MaximizeRowScore();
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
  public void testMaximizeRowScoreGoesRowByRowNoWinningMove() {
    SanguineBoard board = getEmpty3x5Board();
    board.setPawnsAt(0, 4, 1, Player.BLUE);
    board.setPawnsAt(1, 3, 1, Player.RED);
    board.setPawnsAt(2, 2, 1, Player.RED);

    Map<Player, List<Integer>> scoreMap = getEmptyScoreMap();
    // Increase blue score on all rows so red cannot win by placing a 1 value card
    scoreMap.get(Player.BLUE).set(0, 2);
    scoreMap.get(Player.BLUE).set(1, 1);
    scoreMap.get(Player.BLUE).set(2, 2);

    TrackingSanguineModel mockModel = new TrackingSanguineModel(board, getTestHand(Player.RED),
        scoreMap);

    SanguineStrategy strategy = new MaximizeRowScore();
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
  public void testBlueMaximizeRowScoreGoesRowByRow() {
    TrackingSanguineModel mockModel = new TrackingSanguineModel(getEmpty3x5Board(),
        getTestHand(Player.BLUE));
    SanguineStrategy strategy = new MaximizeRowScore();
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
  public void testMaximizeRowScoreStopsAtValidLocationZeroScores() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore blue pawns
    board.setPawnsAt(0, 4, 1, Player.BLUE);
    // Should play a card here
    board.setPawnsAt(1, 3, 1, Player.RED);
    // Should not get to this pawn
    board.setPawnsAt(2, 2, 1, Player.RED);

    TrackingSanguineModel model = new TrackingSanguineModel(board, getTestHand(Player.RED));
    SanguineStrategy strategy = new MaximizeRowScore();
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
  public void testMaximizeRowScoreBlueReversedStopsAtValidLocationZeroScores() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore blue pawns
    board.setPawnsAt(0, 4, 1, Player.RED);
    // Should play a card here
    board.setPawnsAt(1, 3, 1, Player.BLUE);
    // Should not get to this pawn (right to left for blue)
    board.setPawnsAt(1, 1, 1, Player.BLUE);
    // Should not get to this pawn (top to bottom)
    board.setPawnsAt(2, 2, 1, Player.BLUE);

    TrackingSanguineModel model = new TrackingSanguineModel(board, getTestHand(Player.BLUE));
    SanguineStrategy strategy = new MaximizeRowScore();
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

  @Test
  public void testMaximizeRowScoreStopsAtValidLocationNonzeroScores() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore blue pawns
    board.setPawnsAt(0, 4, 1, Player.BLUE);
    // Should not play a card here, cannot win
    board.setPawnsAt(1, 3, 1, Player.RED);
    // Should get to this pawn
    board.setPawnsAt(2, 2, 1, Player.RED);

    Map<Player, List<Integer>> scoreMap = getEmptyScoreMap();
    // Increase blue score on row 2 so it cant win by placing a card there, moving onto row 3
    scoreMap.get(Player.BLUE).set(1, 2);

    TrackingSanguineModel model = new TrackingSanguineModel(board, getTestHand(Player.RED),
        scoreMap);
    SanguineStrategy strategy = new MaximizeRowScore();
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
        1, 4
        2, 0
        2, 1
        2, 2
        """;
    assertEquals(expectedLog, model.getLog());
    assertEquals(new SanguineMove(2, 2, 0), move);
  }

  @Test
  public void testMaximizeRowScoreBlueReversedStopsAtValidLocationNonzeroScores() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore red pawns
    board.setPawnsAt(0, 4, 1, Player.RED);
    // Should not play a card here, cannot win
    board.setPawnsAt(1, 3, 2, Player.BLUE);
    // Should get to this pawn
    board.setPawnsAt(2, 2, 1, Player.BLUE);
    // Should not get here (Right to left)
    board.setPawnsAt(2, 1, 1, Player.BLUE);

    Map<Player, List<Integer>> scoreMap = getEmptyScoreMap();
    // Increase red score on row 2 so it cant win by placing a card there, moving onto row 3
    scoreMap.get(Player.RED).set(1, 2);

    TrackingSanguineModel model = new TrackingSanguineModel(board, getTestHand(Player.BLUE),
        scoreMap);
    SanguineStrategy strategy = new MaximizeRowScore();
    SanguineMove move = strategy.chooseMove(model, Player.BLUE);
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
        """;
    assertEquals(expectedLog, model.getLog());
    assertEquals(new SanguineMove(2, 2, 0), move);
  }

  @Test
  public void testMaximizeRowScoreStopsAtValidLocationNonzeroScoresPlayLosingRow() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore blue pawns
    board.setPawnsAt(0, 4, 1, Player.BLUE);
    // Should not play a card here, cannot win
    board.setPawnsAt(1, 3, 1, Player.RED);
    // Should get to this pawn
    board.setPawnsAt(2, 2, 1, Player.RED);

    Map<Player, List<Integer>> scoreMap = getEmptyScoreMap();
    // Increase blue score on row 2 so it must win by placing a card there
    scoreMap.get(Player.BLUE).set(1, 1);

    List<SanguineCard> newHand = List.of(new BasicSanguineCard("test", 1, 3,
        createTestInfluenceGrid(), Player.RED));

    TrackingSanguineModel model = new TrackingSanguineModel(board, newHand, scoreMap);
    SanguineStrategy strategy = new MaximizeRowScore();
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
  public void testMaximizeRowScoreBlueReversedStopsAtValidLocationNonzeroScoresBlueWinningRow() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore red pawns
    board.setPawnsAt(0, 4, 1, Player.RED);
    // Should not play a card here, already winning
    board.setPawnsAt(1, 3, 2, Player.BLUE);
    // Should get to this pawn
    board.setPawnsAt(2, 2, 1, Player.BLUE);
    // Should not get here (Right to left)
    board.setPawnsAt(2, 1, 1, Player.BLUE);

    Map<Player, List<Integer>> scoreMap = getEmptyScoreMap();
    // Increase blue score on row 2 so it wins the row already, and skips it to move on to row 3
    scoreMap.get(Player.BLUE).set(1, 2);

    TrackingSanguineModel model = new TrackingSanguineModel(board, getTestHand(Player.BLUE),
        scoreMap);
    SanguineStrategy strategy = new MaximizeRowScore();
    SanguineMove move = strategy.chooseMove(model, Player.BLUE);
    String expectedLog = """
        0, 4
        0, 3
        0, 2
        0, 1
        0, 0
        2, 4
        2, 3
        2, 2
        """;
    assertEquals(expectedLog, model.getLog());
    assertEquals(new SanguineMove(2, 2, 0), move);
  }
}
