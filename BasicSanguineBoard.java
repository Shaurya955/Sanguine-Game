package sanguine.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Basic Sanguine board implementation, where it manages conditions on setting it all up.
 * Capable of tracking the full board with pawns, cards, and colors.
 * This subcomponent allows for all the details and conditions of the board
 * to be stored easily as it accounts for any specifications the board has.
 * It also allows for easy access from other classes for testing, implementing, etc.
 */
public class BasicSanguineBoard implements SanguineBoard {
  // We have the main components of the board- a general board,  height, and width
  private final List<List<BoardSpace>> board;
  private final int height; //Invariant: Height should always be greater than zero
  // Enforced by constructor-throws IAE if it is not
  // greater than zero
  private final int width;  // Invariant: Width cannot be an odd number
  // Enforced  by the constructor with width % 2 == 2
  // and throws IAE

  /**
   * In order to make a board however, we create a private helper class.
   * This manages the pawnCount of pawnColor and card on a
   * specific space on the board, with different methods handling scenarios.
   */
  private static class BoardSpace {
    private int pawnCount;
    private Player pawnColor;
    private SanguineCard card;

    /**
     * Initializes the space when the card is null.
     *
     * @param pawnCount how many pawns the space has
     * @param pawnColor the color of the pawn
     */
    BoardSpace(int pawnCount, Player pawnColor) {
      this.pawnCount = pawnCount;
      this.pawnColor = pawnColor;
      this.card = null;
    }

    /**
     * Initializes the space when there is a card.
     *
     * @param pawnCount the number of the pawns on the space
     * @param pawnColor the color of the pawn
     * @param card      the card that is on the space
     */

    BoardSpace(int pawnCount, Player pawnColor, SanguineCard card) {
      this.pawnCount = pawnCount;
      this.pawnColor = pawnColor;
      this.card = card;
    }

    //sets the card on the board
    void setCard(SanguineCard card) {
      this.card = card;
    }

    //sets the pawnCount
    void setPawnCount(int pawnCount) {
      this.pawnCount = pawnCount;
    }

    //sets the pawn color
    void setPawnColor(Player pawnColor) {
      this.pawnColor = pawnColor;
    }

    //gets the card on the space
    SanguineCard getCard() {
      return this.card;
    }

    //gets the pawncolor on the space
    Player getPawnColor() {
      return this.pawnColor;
    }

    //gets the number of pawns on the space
    int getPawnCount() {
      return pawnCount;
    }

    //sees if the space has a card
    boolean hasCard() {
      return card != null;
    }

    //returns copy of a board space
    BoardSpace copy() {
      return new BoardSpace(pawnCount, pawnColor, card);
    }
  }

  /**
   * Construct a new basic Sanguine board.
   * Sets the starting pawns for red and blue, with the first and last rows having 1 pawn per space.
   *
   * @param height the height (#rows) of the board
   * @param width  the width (#columns) of the board
   * @throws IllegalArgumentException if constructor inputs are invalid
   */
  public BasicSanguineBoard(int height, int width) throws IllegalArgumentException {
    //the width must be odd not modulus 2
    if (width % 2 == 0) {
      throw new IllegalArgumentException("Board width must be odd");
    }
    //the width also cant be one or lower
    if (width <= 1) {
      throw new IllegalArgumentException("Board width must be greater than 1");
    }
    // the height must be  greater than 0
    if (height <= 0) {
      throw new IllegalArgumentException("Board height must be greater than 0");
    }

    this.width = width;
    this.height = height;
    //with board, create a new ArrayList with an initial capacity of the current height
    board = new ArrayList<>(height);
    for (int heightIndex = 0; heightIndex < height; heightIndex++) {
      List<BoardSpace> row = new ArrayList<>(width);
      for (int widthIndex = 0; widthIndex < width; widthIndex++) {
        //adds a pawn in every space going down on the far left of the board
        if (widthIndex == 0) {
          row.add(new BoardSpace(1, Player.RED));
          continue;
        }
        if (widthIndex == width - 1) {
          //same logic except we go to the far right and make sure its blue
          row.add(new BoardSpace(1, Player.BLUE));
          continue;
        }
        //for the rest of the spaces, makes sure they are empty
        row.add(new BoardSpace(0, null));
      }
      board.add(row);
    }
  }

  @Override
  public int getPawns(int row, int col) {
    //Makes sure the row and col is not negative and they don't go out of bounds
    if (row < 0 || col < 0 || row > height - 1 || col > width - 1) {
      throw new IllegalArgumentException("Invalid row or column");
    }
    //On the board gets the specific coordinates or row and col and
    // returns the pawnCount
    BoardSpace space = board.get(row).get(col);
    if (space.hasCard()) {
      return 0;
    }
    return space.getPawnCount();
  }

  @Override
  public SanguineCard getCard(int row, int col) {
    //Makes sure the row and col is not negative, and they don't go out of bounds
    if (row < 0 || col < 0 || row > height - 1 || col > width - 1) {
      throw new IllegalArgumentException("Invalid row or column");
    }
    //On the board gets the specific coordinates or row and col and
    // returns the specific card
    return board.get(row).get(col).getCard();
  }

  @Override
  public void addCard(SanguineCard card, int row, int col) throws IllegalArgumentException {
    if (row < 0 || col < 0 || row > height - 1 || col > width - 1) {
      throw new IllegalArgumentException("Invalid row or column");
    }
    if (card.getColor() != board.get(row).get(col).getPawnColor()) {
      throw new IllegalArgumentException("Cannot place card on incorrect color");
    }
    if (board.get(row).get(col).hasCard()) {
      throw new IllegalArgumentException("Cannot place card on existing card");
    }
    if (card.getPawnCost() > getPawns(row, col)) {
      throw new IllegalArgumentException("Card too expensive");
    }
    // Influence grid is always 5x5, so center is at i=2, j=2
    List<List<Boolean>> influenceGrid = card.getGrid();
    for (int influenceRow = 0; influenceRow < influenceGrid.size(); influenceRow++) {
      for (int influenceCol = 0; influenceCol < influenceGrid.get(influenceRow).size();
           influenceCol++) {
        // flip influence if player is Blue (on the right side)
        boolean influence = switch (card.getColor()) {
          case Player.RED -> influenceGrid.get(influenceRow).get(influenceCol);
          case Player.BLUE -> influenceGrid.get(influenceRow).get(
              influenceGrid.get(influenceRow).size() - 1 - influenceCol);
        };
        //From the grid on the card to the board, the coordinates are converted
        int boardRow = row + influenceRow - 2;
        int boardCol = col + influenceCol - 2;
        if (boardRow < 0 || boardCol < 0 || boardRow > height - 1 || boardCol > width - 1) {
          continue;
        }
        BoardSpace space = board.get(boardRow).get(boardCol);
        if (space.hasCard()) {
          continue;
        }
        //sets the card based on the influence
        if (space.getPawnColor() == card.getColor() || space.getPawnCount() == 0) {
          if (influenceRow == 2 && influenceCol == 2) {
            space.setCard(card);
          } else if (influence) {
            int newPawnCount = space.getPawnCount() + 1;
            space.setPawnCount(Math.min(3, newPawnCount));
            space.setPawnColor(card.getColor());
          }
        } else if (influence) {
          space.setPawnColor(card.getColor());
        }
      }
    }
  }

  //returns the width of the board(cols)
  @Override
  public int getWidth() {
    return this.width;
  }

  //returns the height of the board(rows)
  @Override
  public int getHeight() {
    return this.height;
  }

  @Override
  public Player getPawnColor(int row, int col) {
    if (row < 0 || col < 0 || row > height - 1 || col > width - 1) {
      throw new IllegalArgumentException("Invalid row or column");
    }
    return board.get(row).get(col).getPawnColor();
  }

  private void setSpace(int row, int col, BoardSpace space) {
    board.get(row).set(col, space);
  }

  @Override
  public void setPawnsAt(int row, int col, int pawnCount, Player color) {
    board.get(row).get(col).setPawnCount(pawnCount);
    board.get(row).get(col).setPawnColor(color);
  }

  //creates a copy of the board
  @Override
  public SanguineBoard copy() {
    BasicSanguineBoard newBoard = new BasicSanguineBoard(this.height, this.width);
    for (int heightIndex = 0; heightIndex < height; heightIndex++) {
      for (int widthIndex = 0; widthIndex < width; widthIndex++) {
        newBoard.setSpace(heightIndex, widthIndex, board.get(heightIndex).get(widthIndex).copy());
      }
    }
    return newBoard;
  }
}
