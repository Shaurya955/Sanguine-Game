package sanguine.strategies;

import static org.junit.Assert.assertEquals;
import static sanguine.TestHelpers.createTestInfluenceGrid;
import static sanguine.TestHelpers.getEmpty3x5Board;
import static sanguine.TestHelpers.getEmptyScoreMap;
import static sanguine.TestHelpers.getFullTestHand;
import static sanguine.TestHelpers.getTestHand;

import java.util.List;
import java.util.Map;
import org.junit.Test;
import sanguine.model.BasicSanguineCard;
import sanguine.model.Player;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineCard;

/**
 * Tests the ControlBoard sanguine strategy, which picks the move that controls the most cells.
 */
public class TestControlBoard {
  @Test
  public void testControlBoardGoesRowByRowNoPawns() {
    TrackingSanguineModel mockModel = new TrackingSanguineModel(getEmpty3x5Board(),
        getFullTestHand(Player.RED));
    SanguineStrategy strategy = new ControlBoard();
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
  public void testControlBoardGoesRowByRowNoWinningMove() {
    SanguineBoard board = getEmpty3x5Board();
    board.setPawnsAt(0, 4, 1, Player.BLUE);
    board.setPawnsAt(1, 3, 1, Player.RED);
    board.setPawnsAt(2, 2, 1, Player.RED);

    Map<Player, List<Integer>> scoreMap = getEmptyScoreMap();
    // Increase blue score on all rows so red cannot win by placing a 1 value card
    scoreMap.get(Player.BLUE).set(0, 2);
    scoreMap.get(Player.BLUE).set(1, 1);
    scoreMap.get(Player.BLUE).set(2, 2);

    TrackingSanguineModel mockModel = new TrackingSanguineModel(board, getFullTestHand(Player.RED),
        scoreMap);

    SanguineStrategy strategy = new ControlBoard();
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

    assertEquals(new SanguineMove(2, 2, 2), move);
  }

  @Test
  public void testBlueControlBoardGoesRowByRow() {
    TrackingSanguineModel mockModel = new TrackingSanguineModel(getEmpty3x5Board(),
        getFullTestHand(Player.BLUE));
    SanguineStrategy strategy = new ControlBoard();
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
  public void testControlBoardStopsAtValidLocationZeroScores() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore blue pawns
    board.setPawnsAt(0, 4, 1, Player.BLUE);
    // Should play a card here
    board.setPawnsAt(1, 3, 1, Player.RED);
    // Should not get to this pawn
    board.setPawnsAt(2, 2, 1, Player.RED);

    TrackingSanguineModel model = new TrackingSanguineModel(board, getFullTestHand(Player.RED));
    SanguineStrategy strategy = new ControlBoard();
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
        2, 3
        2, 4
        """;
    assertEquals(expectedLog, model.getLog());

    assertEquals(2, move.row);
    assertEquals(2, move.col);
    assertEquals(2, move.handIndex);
    assertEquals(new SanguineMove(2, 2, 2), move);
  }

  @Test
  public void testControlBoardBlueReversedStopsAtValidLocationZeroScores() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore blue pawns
    board.setPawnsAt(0, 4, 1, Player.RED);
    // Should play a card here
    board.setPawnsAt(1, 3, 1, Player.BLUE);
    // Should not get to this pawn (right to left for blue)
    board.setPawnsAt(1, 1, 1, Player.BLUE);
    // Should not get to this pawn (top to bottom)
    board.setPawnsAt(2, 2, 1, Player.BLUE);

    TrackingSanguineModel model = new TrackingSanguineModel(board, getFullTestHand(Player.BLUE));
    SanguineStrategy strategy = new ControlBoard();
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
        2, 1
        2, 0
        """;
    assertEquals(expectedLog, model.getLog());

    assertEquals(2, move.row);
    assertEquals(2, move.col);
    assertEquals(2, move.handIndex);
    assertEquals(new SanguineMove(2, 2, 2), move);
  }

  @Test
  public void testControlBoardStopsAtValidLocationNonzeroScores() {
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

    TrackingSanguineModel model = new TrackingSanguineModel(board, getFullTestHand(Player.RED),
        scoreMap);
    SanguineStrategy strategy = new ControlBoard();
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
        2, 3
        2, 4
        """;
    assertEquals(expectedLog, model.getLog());

    assertEquals(2, move.row);
    assertEquals(2, move.col);
    assertEquals(2, move.handIndex);
    assertEquals(new SanguineMove(2, 2, 2), move);
  }

  @Test
  public void testControlBoardBlueReversedStopsAtValidLocationNonzeroScores() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore red pawns
    board.setPawnsAt(0, 4, 1, Player.RED);
    board.setPawnsAt(1, 3, 2, Player.BLUE);
    board.setPawnsAt(2, 2, 1, Player.BLUE);
    board.setPawnsAt(2, 1, 1, Player.BLUE);

    Map<Player, List<Integer>> scoreMap = getEmptyScoreMap();
    // Increase red score on row 2 so it cant win by placing a card there, moving onto row 3
    scoreMap.get(Player.RED).set(1, 2);

    TrackingSanguineModel model = new TrackingSanguineModel(board, getFullTestHand(Player.BLUE),
        scoreMap);
    SanguineStrategy strategy = new ControlBoard();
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
        2, 1
        2, 0
        """;
    assertEquals(expectedLog, model.getLog());

    assertEquals(2, move.row);
    assertEquals(2, move.col);
    assertEquals(2, move.handIndex);
    assertEquals(new SanguineMove(2, 2, 2), move);
  }

  @Test
  public void testControlBoardStopsAtValidLocationNonzeroScoresPlayLosingRow() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore blue pawns
    board.setPawnsAt(0, 4, 1, Player.BLUE);
    board.setPawnsAt(1, 3, 1, Player.RED);
    board.setPawnsAt(2, 2, 1, Player.RED);

    TrackingSanguineModel model = new TrackingSanguineModel(board, getFullTestHand(Player.RED));
    SanguineStrategy strategy = new ControlBoard();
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
        2, 3
        2, 4
        """;
    assertEquals(expectedLog, model.getLog());


    assertEquals(2, move.row);
    assertEquals(2, move.col);
    assertEquals(2, move.handIndex);
    assertEquals(new SanguineMove(2, 2, 2), move);
  }

  @Test
  public void testControlBoardBlueReversedStopsAtValidLocationNonzeroScoresBlueWinningRow() {
    SanguineBoard board = getEmpty3x5Board();
    // Should ignore red pawns
    board.setPawnsAt(0, 4, 1, Player.RED);
    // Should not play a card here, already winning
    board.setPawnsAt(1, 0, 2, Player.BLUE);
    // Should get to this pawn
    board.setPawnsAt(2, 2, 1, Player.BLUE);
    // Should not get here (Right to left)
    board.setPawnsAt(2, 1, 1, Player.BLUE);

    TrackingSanguineModel model = new TrackingSanguineModel(board, getFullTestHand(Player.BLUE));
    SanguineStrategy strategy = new ControlBoard();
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
        2, 1
        2, 0
        """;
    assertEquals(expectedLog, model.getLog());

    assertEquals(2, move.row);
    assertEquals(2, move.col);
    assertEquals(2, move.handIndex);
    assertEquals(new SanguineMove(2, 2, 2), move);
  }
}
