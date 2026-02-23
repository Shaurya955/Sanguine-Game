package sanguine.strategies;

import java.util.Objects;

/**
 * Class that represents a move which can be played in a game of sanguine.
 */
public class SanguineMove {
  public final boolean pass;
  public final int row;
  public final int col;
  public final int handIndex;

  /**
   * Constructs a card placement move that can be executed on the board.
   *
   * @param row the row to place the card on
   * @param col the column to place the card on
   * @param handIndex the index of the current players hand for the moved card to be taken from
   */
  public SanguineMove(int row, int col, int handIndex) {
    this.row = row;
    this.col = col;
    this.handIndex = handIndex;
    this.pass = false;
  }

  /**
   * Empty constructor to represent a pass move, where no cards are placed.
   */
  public SanguineMove() {
    this.row = 0;
    this.col = 0;
    this.handIndex = 0;
    this.pass = true;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (!(obj instanceof SanguineMove other)) {
      return false;
    }
    return this.pass == other.pass && this.row == other.row && this.col == other.col
        && this.handIndex == other.handIndex;
  }

  @Override
  public int hashCode() {
    return Objects.hash(pass, row, col, handIndex);
  }
}
