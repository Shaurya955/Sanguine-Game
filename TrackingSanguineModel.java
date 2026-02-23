package sanguine.strategies;

import static sanguine.TestHelpers.createTestInfluenceGrid;
import static sanguine.TestHelpers.getEmpty3x5Board;
import static sanguine.TestHelpers.getEmptyScoreMap;
import static sanguine.TestHelpers.getTestHand;

import java.util.List;
import java.util.Map;
import sanguine.model.BasicSanguineCard;
import sanguine.model.ModelMoveListener;
import sanguine.model.Player;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineCard;
import sanguine.model.SanguineModel;

/**
 * A mock SanguineModel that tracks the coordinates when getPawns is called.
 */
public class TrackingSanguineModel implements SanguineModel {
  private final StringBuilder log;
  private final SanguineBoard board;
  private final List<SanguineCard> hand;
  private final Map<Player, List<Integer>> scoreMap;

  /**
   * Instantiates the log for the tracking model with an empty 3x5 board.
   */
  public TrackingSanguineModel() {
    log = new StringBuilder();
    this.board = getEmpty3x5Board();
    this.hand = getTestHand(Player.RED);
    this.scoreMap = getEmptyScoreMap();
  }

  /**
   * Instantiates the log for the tracking model with the given board and hand.
   */
  public TrackingSanguineModel(SanguineBoard board, List<SanguineCard> hand) {
    log = new StringBuilder();
    this.board = board;
    this.hand = hand;
    this.scoreMap = getEmptyScoreMap();
  }

  /**
   * Instantiates the log for the tracking model with the given board, hand, and scores.
   */
  public TrackingSanguineModel(SanguineBoard board, List<SanguineCard> hand,
                               Map<Player, List<Integer>> scoreMap) {
    log = new StringBuilder();
    this.board = board;
    this.hand = hand;
    this.scoreMap = scoreMap;
  }

  @Override
  public void startGame(List<SanguineCard> redDeck, List<SanguineCard> blueDeck, int numCardsDealt,
                        boolean shuffle) throws IllegalArgumentException {

  }

  @Override
  public void placeCard(int cardIndex, int row, int col) throws IllegalArgumentException {

  }

  @Override
  public void drawCard() {

  }

  @Override
  public void passTurn() {

  }

  @Override
  public boolean isGameOver() {
    return false;
  }

  @Override
  public int getRows() {
    if (board != null) {
      return board.getHeight();
    }
    return 3;
  }

  @Override
  public Player getCurrentPlayer() {
    return null;
  }

  @Override
  public int getCols() {
    if (board != null) {
      return board.getWidth();
    }
    return 5;
  }

  @Override
  public List<SanguineCard> getHand() {
    if (hand != null) {
      return hand;
    }
    return List.of(new BasicSanguineCard("test", 1, 2,
        createTestInfluenceGrid(), Player.RED));
  }

  @Override
  public List<SanguineCard> getHand(Player player) {
    return List.of();
  }

  @Override
  public Player getWinner() {
    return null;
  }

  @Override
  public Map<Player, List<Integer>> getPlayerScores() {
    return scoreMap;
  }

  @Override
  public Map<Player, Integer> getTotalScores() {
    return Map.of();
  }

  @Override
  public SanguineBoard getBoardCopy() {
    return board;
  }

  @Override
  public int getPawns(int row, int col) {
    log.append("%d, %d\n".formatted(row, col));
    if (board != null) {
      return board.getPawns(row, col);
    }
    return 0;
  }

  @Override
  public SanguineCard getCard(int row, int col) {
    if (board != null) {
      return board.getCard(row, col);
    }
    return null;
  }

  @Override
  public Player getPawnColor(int row, int col) {
    if (board != null) {
      return board.getPawnColor(row, col);
    }
    return null;
  }

  @Override
  public void subscribe(ModelMoveListener listener) {

  }

  public String getLog() {
    return log.toString();
  }
}
