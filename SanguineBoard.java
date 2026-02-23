package sanguine.model;

/**
 * A board for the game of Sanguine.
 * This mainly manages cards and pawns as it also sets everything up.
 */
public interface SanguineBoard {

  /**
   * Gets the number of pawns at the given position on the board.
   *
   * @param row the row (Y) of the board
   * @param col the column (X) of the board
   * @return number of pawns at the position row, col
   */
  int getPawns(int row, int col) throws IllegalArgumentException;

  /**
   * Gets the card at the given position on the board.
   *
   * @param row the row (Y) of the board
   * @param col the column (X) of the board
   * @return card at the position row, col
   */
  SanguineCard getCard(int row, int col) throws IllegalArgumentException;

  /**
   * Adds card to the board and updates the influence.
   *
   * @param card card to add to the board
   * @param row  board row
   * @param col  board column
   */
  void addCard(SanguineCard card, int row, int col) throws IllegalArgumentException;

  /**
   * Gets the width of this Sanguine board.
   *
   * @return width (#columns) of the board
   */
  int getWidth();

  /**
   * Gets the height of this Sanguine board.
   *
   * @return height (#rows) of the board
   */
  int getHeight();

  /**
   * Gets the color of the pawns at the given space.
   *
   * @param row of the board
   * @param col of the board
   * @return player who owns the pawns
   */
  Player getPawnColor(int row, int col);

  /**
   * Gets a deep copy of the current Sanguine board.
   *
   * @return new copy of the current board
   */
  SanguineBoard copy();

  /**
   * Sets the pawn count and color at the given position on the board.
   *
   * @param row the row for the cell to modify
   * @param col the column for the cell to modify
   * @param pawnCount the number of pawns to set the cell to have
   * @param color the player color to set pawns at the cell to
   */
  void setPawnsAt(int row, int col, int pawnCount, Player color);
}
