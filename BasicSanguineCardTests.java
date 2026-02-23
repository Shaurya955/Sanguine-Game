package sanguine.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static sanguine.TestHelpers.createTestInfluenceGrid;

import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

/**
 * Test the basic Sanguine cards.
 */
public class BasicSanguineCardTests {
  @Test
  public void testValidSanguineCardConstruction() {
    new BasicSanguineCard("Test", 3, 3, createTestInfluenceGrid(),
        Player.RED);
  }

  @Test
  public void testInvalidSanguineCardConstruction() {
    // Pawn cost too high
    assertThrows(IllegalArgumentException.class, () -> new BasicSanguineCard("Elf",
        4, 3, createTestInfluenceGrid(),
        Player.RED));

    // Pawn cost too low
    assertThrows(IllegalArgumentException.class, () -> new BasicSanguineCard("Test",
        0, 3, createTestInfluenceGrid(),
        Player.RED));

    //Pawn cost is negative
    assertThrows(IllegalArgumentException.class, () -> new BasicSanguineCard("Test",
        -3, 3, createTestInfluenceGrid(),
        Player.RED));
    //Value is less than 1
    assertThrows(IllegalArgumentException.class, () -> new BasicSanguineCard("Test",
        3, 0, createTestInfluenceGrid(),
        Player.RED));

    //Value is less than 0
    assertThrows(IllegalArgumentException.class, () -> new BasicSanguineCard("Test",
        3, -3, createTestInfluenceGrid(),
        Player.RED));

    // Grid incorrect size
    //Also applies with an incorrect row size as well
    assertThrows(IllegalArgumentException.class, () -> {
      List<List<Boolean>> grid = createTestInfluenceGrid();
      grid.remove(2);
      new BasicSanguineCard("Test", 2, 3, grid, Player.RED);
    });
    //grid is null
    assertThrows(IllegalArgumentException.class, () -> new BasicSanguineCard("Test",
        3, 3, null, Player.RED));
    //Tests the grid size if it is higher than five, in where it will throw an Illegal argument
    assertThrows(IllegalArgumentException.class, () -> {
      List<List<Boolean>> invalidGrid = new ArrayList<>();
      for (int i = 0; i < 6; i++) {
        invalidGrid.add(List.of(
            Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE
        ));
      }
      new BasicSanguineCard("Test", 3, 3, invalidGrid, Player.RED);
    });

  }

  @Test
  public void testGetName() {
    SanguineCard testCard =
        new BasicSanguineCard("Test", 3, 3, createTestInfluenceGrid(),
            Player.RED);

    assertEquals("Test", testCard.getName());
  }

  @Test
  public void testGetPawnCost() {
    SanguineCard testCard =
        new BasicSanguineCard("Test", 3, 3, createTestInfluenceGrid(),
            Player.RED);

    assertEquals(3, testCard.getPawnCost());
  }

  @Test
  public void testGetValue() {
    SanguineCard testCard =
        new BasicSanguineCard("Test", 3, 6, createTestInfluenceGrid(),
            Player.RED);

    assertEquals(6, testCard.getValue());
  }

  @Test
  public void testGetGrid() {
    SanguineCard testCard =
        new BasicSanguineCard("Test", 3, 3, createTestInfluenceGrid(),
            Player.RED);

    assertEquals(5, testCard.getGrid().size());

    List<List<Boolean>> testGrid = createTestInfluenceGrid();
    for (int index = 0; index < 5; index++) {
      assertEquals(testGrid.get(index), testCard.getGrid().get(index));
    }
  }

  @Test
  public void testGetColor() {
    SanguineCard redTestCard = new BasicSanguineCard("Test", 3, 3,
        createTestInfluenceGrid(), Player.RED);
    assertEquals(Player.RED, redTestCard.getColor());

    SanguineCard blueTestCard = new BasicSanguineCard("Test", 3, 3,
        createTestInfluenceGrid(), Player.BLUE);
    assertEquals(Player.BLUE, blueTestCard.getColor());
  }

  //Tests if two cards are equal
  @Test
  public void testEquals() {
    BasicSanguineCard firstCard = new BasicSanguineCard("Test", 3, 3,
        createTestInfluenceGrid(), Player.RED);
    BasicSanguineCard secondCard = new BasicSanguineCard("Test", 3, 3,
        createTestInfluenceGrid(), Player.RED);

    assertEquals(firstCard, secondCard);
  }

  //Tests hashcode as well to see if both objects have the same
  @Test
  public void testHashCode() {
    BasicSanguineCard firstCard = new BasicSanguineCard("Test", 3, 3,
        createTestInfluenceGrid(), Player.RED);
    BasicSanguineCard secondCard = new BasicSanguineCard("Test", 3, 3,
        createTestInfluenceGrid(), Player.RED);
    assertEquals(firstCard.hashCode(), secondCard.hashCode());
  }
}
