package sanguine.controller;

import java.util.ArrayList;
import java.util.List;
import sanguine.view.CardListener;
import sanguine.view.GuiSanguineView;

/**
 * This serves as mock of view, which is useful for testing the controller.
 * As a result, in implemenets the GUISanguineView Interface
 */
public class GuiSanguineViewMock implements GuiSanguineView {
  private StringBuilder log;
  private CardListener cardListener;

  /**
   * This constructor initializes the log to be a new StringBuilder.
   */
  public GuiSanguineViewMock() {
    log = new StringBuilder();
  }

  @Override
  public void refresh() {
    log.append("refresh\n");
  }

  @Override
  public void makeVisible() {
    log.append("visible\n");
  }

  @Override
  public void subscribe(CardListener listener) {
    cardListener = listener;
  }

  @Override
  public void selectCard(int handIndex) {
    log.append("selecting card ").append(handIndex).append("\n");
  }

  @Override
  public void selectCell(int row, int col) {
    log.append("selecting cell ").append(row).append(" ").append(col).append("\n");
  }

  @Override
  public void showMessage(String message) {
    log.append("message: ").append(message).append("\n");
  }

  @Override
  public void setTitle(String title) {
    log.append("set title: ").append(title).append("\n");
  }

  /**
   * With whatever the log appends, it returns whatever the result.
   *
   * @return the resulting string.
   */

  public String getLog() {
    return log.toString();
  }

  /**
   * Since we cannot have an actual view, we lay it out in where
   * it records the position the user is selecting for the card.
   *
   * @param index is the handindex of the card.
   */

  public void simulateSelectCard(int index) {
    cardListener.handleSelectCard(index);
  }

  /**
   * When a user selects the cell, it records the proper coordinates.
   *
   * @param row is the row that is being selected.
   * @param col is the column that is being selected.
   */

  public void simulateSelectCell(int row, int col) {
    cardListener.handleSelectCell(col, row);
  }

  /**
   * When a user hits the C key, it simulates that the card was placed.
   */
  public void simulateConfirmPlace() {
    cardListener.handleConfirmPlace();
  }

  /**
   * When a user hits the P key, it simulates the message that the turn was passed.
   */

  public void simulatePassTurn() {
    cardListener.handlePassTurn();
  }
}
