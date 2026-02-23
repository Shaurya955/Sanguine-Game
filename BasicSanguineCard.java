package sanguine.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * This represents a BasicSanguineCard and the elements it has.
 * This class stores all the card details in one area so it can easily be accessed
 * If we look at one card, it has a name, the pawnCost, the value,
 * the owner of the card, and the influence grid.
 * Therefore, we can create the fields accordingly.
 */
public class BasicSanguineCard implements SanguineCard {
  private final String name;
  private final int pawnCost; //Invariant: pawnCost can never be greater than 3
  //or less than one-throws IAE in constructor if it is
  private final int value;    //Invariant: Value cannot be less than 1-throws an
  // IAE in the constructor if it is
  private final List<List<Boolean>> grid; //Invariant: Grid cannot be null-
  // throws IAE if it is in the constructor
  private final Player player;

  /**
   * Constructs a new basic sanguine card based on the given parameters.
   *
   * @param name     name of the card
   * @param pawnCost pawn cost of the card
   * @param value    value of the card
   * @param grid     influence grid of the card
   */
  public BasicSanguineCard(String name, int pawnCost, int value, List<List<Boolean>> grid,
                           Player player) {
    //If pawn cost is not between 1 and 3, it throws an IAE
    if (pawnCost < 1 || pawnCost > 3) {
      throw new IllegalArgumentException("pawnCost must be between 1 and 3");
    }
    //If the value is not 1 or higher it throws an IAE
    if (value < 1) {
      throw new IllegalArgumentException("Value must be 1 or higher");
    }
    //If grid is null or nonexistent, it throws an IAE
    if (grid == null) {
      throw new IllegalArgumentException("Grid is null");
    }
    //If influence grid is not 5 by 5, it throws an IAE
    if (grid.size() != 5) {
      throw new IllegalArgumentException("Grid size must be 5");
    }
    //Goes through each row size and makes sure its 5
    for (List<Boolean> row : grid) {
      if (row.size() != 5) {
        throw new IllegalArgumentException("Grid row size must be 5");
      }
    }
    //Constructs if all conditions pass
    this.name = name;
    this.pawnCost = pawnCost;
    this.value = value;
    this.grid = grid;
    this.player = player;
  }

  @Override
  public Player getColor() {
    return player;
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public int getPawnCost() {
    return pawnCost;
  }

  @Override
  public int getValue() {
    return value;
  }

  @Override
  public List<List<Boolean>> getGrid() {
    //Constructs a new ArrayList to represent a copy of the grid
    List<List<Boolean>> newGrid = new ArrayList<>();
    for (List<Boolean> row : grid) {
      List<Boolean> newRow = new ArrayList<>(row);
      //Adds a new row based on the original grid size
      newGrid.add(newRow);
    }
    return newGrid;
  }

  /**
   * This method checks if two cards are equal, in which
   * it is specified they are equal if they have the same name, pawnCost,
   * Value, and grid.
   *
   * @param o is the object that is being compared with
   * @return true if the two cards are the same with their name, value, pawnCost, value, and grid
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof BasicSanguineCard)) {
      return false;
    }

    BasicSanguineCard that = (BasicSanguineCard) o;
    return this.getName().equals(that.getName())
        && this.getPawnCost() == that.getPawnCost()
        && this.getValue() == that.getValue()
        && this.getGrid().equals(that.getGrid());
  }

  /**
   * Verifies the two objects being
   * equal by assigning a unique code to see
   * if it matches.
   *
   * @return the hashcode that represents the object or in this case the card.
   */
  @Override
  public int hashCode() {
    return Objects.hash(player, name, pawnCost, value, grid);
  }
}
