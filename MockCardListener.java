package sanguine.controller;

import sanguine.view.CardListener;


/**
 * This is a mock for our cardlistener where it handles the methods within it to simulate it.
 */
public class MockCardListener implements CardListener {
  private StringBuilder log;

  /**
   * This constructor initializes the log to be a new StringBuilder.
   */

  public MockCardListener() {
    log = new StringBuilder();
  }

  @Override
  public void handleSelectCard(int handIndex) {
    log.append("Selected Card ").append(handIndex).append("\n");
  }

  @Override
  public void handleSelectCell(int boardX, int boardY) {
    log.append("Selected Cell at row: ").append(boardY).append(" col: ").append(boardX)
        .append("\n");
  }

  @Override
  public void handleConfirmPlace() {
    log.append("Confirm Place\n");
  }

  @Override
  public void handlePassTurn() {
    log.append("Pass Turn\n");
  }

  /**
   * With whatever the log appends, it returns whatever the result.
   *
   * @return the resulting string.
   */
  public String getLog() {
    return log.toString();
  }
}
