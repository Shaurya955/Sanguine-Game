package sanguine.model;

import java.util.List;
import java.util.Map;

/**
 * Composes a SanguineModel to only provide access to read-only methods.
 */
public class ReadOnlySanguineModelAdapter implements ReadOnlySanguineModel {
  private SanguineModel model;

  /**
   * Composes a SanguineModel to be accessible only through read-only methods.
   *
   * @param model the model to be made read-only
   */
  public ReadOnlySanguineModelAdapter(SanguineModel model) {
    this.model = model;
  }

  @Override
  public boolean isGameOver() {
    return model.isGameOver();
  }

  @Override
  public int getRows() {
    return model.getRows();
  }

  @Override
  public Player getCurrentPlayer() {
    return model.getCurrentPlayer();
  }

  @Override
  public int getCols() {
    return model.getCols();
  }

  @Override
  public List<SanguineCard> getHand() {
    return model.getHand();
  }

  @Override
  public List<SanguineCard> getHand(Player player) {
    return model.getHand(player);
  }

  @Override
  public Player getWinner() {
    return model.getWinner();
  }

  @Override
  public Map<Player, List<Integer>> getPlayerScores() {
    return model.getPlayerScores();
  }

  @Override
  public Map<Player, Integer> getTotalScores() {
    return model.getTotalScores();
  }

  @Override
  public SanguineBoard getBoardCopy() {
    return model.getBoardCopy();
  }

  @Override
  public int getPawns(int row, int col) {
    return model.getPawns(row, col);
  }

  @Override
  public SanguineCard getCard(int row, int col) {
    return model.getCard(row, col);
  }

  @Override
  public Player getPawnColor(int row, int col) {
    return model.getPawnColor(row, col);
  }

  @Override
  public void subscribe(ModelMoveListener listener) {
    model.subscribe(listener);
  }
}
