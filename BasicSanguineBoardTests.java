package sanguine.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;

import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

/**
 * Test a basic Sanguine board.
 */
public class BasicSanguineBoardTests {
  @Test
  public void testWidthHeight() {
    SanguineBoard board = new BasicSanguineBoard(3, 5);
    assertEquals(5, board.getWidth());
    assertEquals(3, board.getHeight());
  }

  @Test
  public void testInvalidParameters() {
    //If width is even
    assertThrows(IllegalArgumentException.class, () -> new BasicSanguineBoard(3, 4));
    //If width is 0(not greater than 1)
    assertThrows(IllegalArgumentException.class, () -> new BasicSanguineBoard(3, 0));
    //If width is 1(not greater)
    assertThrows(IllegalArgumentException.class, () -> new BasicSanguineBoard(3, 1));
    //If height is negative
    assertThrows(IllegalArgumentException.class, () -> new BasicSanguineBoard(-4, 5));
  }

  @Test
  public void testGetPawns() {
    SanguineBoard board = new BasicSanguineBoard(3, 5);
    //Sees if pawns exist at the end of each row with one each end
    for (int row = 0; row < board.getHeight(); row++) {
      assertEquals(1, board.getPawns(row, 0));
      assertEquals(1, board.getPawns(row, 4));
    }
    assertThrows(IllegalArgumentException.class, () -> board.getPawns(-1, 0));
    assertThrows(IllegalArgumentException.class, () -> board.getPawns(0, -1));
    assertThrows(IllegalArgumentException.class, () -> board.getPawns(8, 0));
    assertThrows(IllegalArgumentException.class, () -> board.getPawns(0, 9));
  }

  @Test
  public void testGetCard() {
    SanguineBoard board = new BasicSanguineBoard(3, 5);
    List<List<Boolean>> grid = new ArrayList<>();

    for (int i = 0; i < 5; i++) {
      grid.add(List.of(
          Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE
      ));
    }
    SanguineCard card = new BasicSanguineCard("Test", 1, 3, grid, Player.RED);
    board.addCard(card, 0, 0);
    assertEquals(card, board.getCard(0, 0));

    assertThrows(IllegalArgumentException.class, () -> board.getCard(-1, 0));
    assertThrows(IllegalArgumentException.class, () -> board.getCard(0, -1));
    assertThrows(IllegalArgumentException.class, () -> board.getCard(8, 0));
    assertThrows(IllegalArgumentException.class, () -> board.getCard(0, 9));
  }

  @Test
  public void testCopy() {
    //tests to see if the copy of the board has the same elements starting
    SanguineBoard board = new BasicSanguineBoard(3, 5);
    SanguineBoard boardCopy = board.copy();
    assertEquals(board.getHeight(), boardCopy.getHeight());
    assertEquals(board.getWidth(), boardCopy.getWidth());
    assertEquals(board.getPawns(0, 0), boardCopy.getPawns(0, 0));
    List<List<Boolean>> grid = new ArrayList<>();

    for (int i = 0; i < 5; i++) {
      grid.add(List.of(
          Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE
      ));
    }
    SanguineCard card = new BasicSanguineCard("Test", 1, 3, grid, Player.RED);
    //We have to add the card twice since they are independent
    board.addCard(card, 0, 0);
    assertNull(boardCopy.getCard(0, 0));

    boardCopy.addCard(card, 0, 0);
    assertEquals(board.getCard(0, 0), boardCopy.getCard(0, 0));
  }


  @Test
  public void testAddCard() {
    SanguineBoard board = new BasicSanguineBoard(3, 5);
    List<List<Boolean>> influenceGrid = new ArrayList<>(5);
    for (int i = 0; i < 5; i++) {
      List<Boolean> innerList = List.of(false, false, true, false, false);
      influenceGrid.add(innerList);
    }

    board.addCard(new BasicSanguineCard("Test", 1, 1, influenceGrid,
        Player.RED), 0, 0);

    assertEquals(
        new BasicSanguineCard("Test", 1, 1, influenceGrid, Player.RED),
        board.getCard(0, 0)
    );

    assertEquals(2, board.getPawns(1, 0));
    assertEquals(2, board.getPawns(2, 0));

    assertEquals(0, board.getPawns(0, 1));
    assertEquals(0, board.getPawns(1, 1));

    assertEquals(1, board.getPawns(0, 4));
    assertEquals(1, board.getPawns(1, 4));
  }

  @Test
  public void testInvalidAddCard() {
    SanguineBoard board = new BasicSanguineBoard(3, 5);
    List<List<Boolean>> influenceGrid = new ArrayList<>(5);
    for (int i = 0; i < 5; i++) {
      List<Boolean> innerList = List.of(false, false, true, false, false);
      influenceGrid.add(innerList);
    }

    assertThrows(IllegalArgumentException.class, () -> board.addCard(
        new BasicSanguineCard("Test", 1, 1, influenceGrid, Player.RED),
        -1, 0));
    assertThrows(IllegalArgumentException.class, () -> board.addCard(
        new BasicSanguineCard("Test", 1, 1, influenceGrid, Player.RED),
        0, -1));
    assertThrows(IllegalArgumentException.class, () -> board.addCard(
        new BasicSanguineCard("Test", 1, 1, influenceGrid, Player.RED),
        3, 0));
    assertThrows(IllegalArgumentException.class, () -> board.addCard(
        new BasicSanguineCard("Test", 1, 1, influenceGrid, Player.RED),
        0, 5));
    assertThrows(IllegalArgumentException.class, () -> board.addCard(
        new BasicSanguineCard("Test", 1, 1, influenceGrid, Player.RED),
        0, 1));
    assertThrows(IllegalArgumentException.class, () -> board.addCard(
        new BasicSanguineCard("Test", 2, 1, influenceGrid, Player.RED),
        0, 0));
    assertThrows(IllegalArgumentException.class, () -> board.addCard(
        new BasicSanguineCard("Test", 1, 1, influenceGrid, Player.RED),
        0, 4));
    board.addCard(new BasicSanguineCard("Test", 1, 1, influenceGrid,
        Player.RED), 0, 0);
    assertThrows(IllegalArgumentException.class, () -> board.addCard(
        new BasicSanguineCard("Test", 1, 1, influenceGrid, Player.RED),
        0, 0));
  }
}
