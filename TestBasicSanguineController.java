package sanguine.controller;

import static org.junit.Assert.assertEquals;
import static sanguine.TestHelpers.getValidDeck;

import java.util.List;
import org.junit.Test;
import sanguine.model.BasicSanguineModel;
import sanguine.model.Player;
import sanguine.model.SanguineCard;
import sanguine.model.SanguineModel;


/**
 * This tests the BasicSanguineController and each method to make sure it is communicating
 * to the view correctly.
 */
public class TestBasicSanguineController {
  @Test
  public void testBasicSanguineControllerStartGame() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    String expectedLog = "";
    assertEquals(expectedLog, viewPlayerRed.getLog());
    assertEquals(expectedLog, viewPlayerBlue.getLog());

    expectedLog = "";
    assertEquals(expectedLog, viewPlayerRed.getLog());
    assertEquals(expectedLog, viewPlayerBlue.getLog());

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    expectedLog = """
        visible
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
    assertEquals(expectedLog, viewPlayerBlue.getLog());

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
    expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());
  }

  @Test
  public void testBasicSanguineControllerSelectCard() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulateSelectCard(3);

    String expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting card 3
        refresh
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
    expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());

    viewPlayerBlue.simulateSelectCard(2);

    expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting card 3
        refresh
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
    expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());
  }

  @Test
  public void testBasicSanguineControllerSelectCell() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulateSelectCell(1, 2);

    String expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting cell 1 2
        refresh
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
    expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());

    viewPlayerBlue.simulateSelectCell(3, 2);

    expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting cell 1 2
        refresh
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
    expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());
  }

  @Test
  public void testBasicSanguineControllerConfirmPlace() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulateSelectCell(1, 0);
    viewPlayerRed.simulateSelectCard(0);

    viewPlayerRed.simulateConfirmPlace();

    String expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting cell 1 0
        refresh
        selecting card 0
        refresh
        set title: Player RED, please wait
        refresh
        selecting card -1
        selecting cell -1 -1
        refresh
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
    expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        set title: Your turn player BLUE to make a move...
        refresh
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());

    viewPlayerBlue.simulateSelectCell(3, 2);
    viewPlayerBlue.simulateSelectCard(2);

    viewPlayerBlue.simulateConfirmPlace();

    expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting cell 1 0
        refresh
        selecting card 0
        refresh
        set title: Player RED, please wait
        refresh
        selecting card -1
        selecting cell -1 -1
        refresh
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
    expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        set title: Your turn player BLUE to make a move...
        refresh
        selecting cell 3 2
        refresh
        selecting card 2
        refresh
        message: Invalid row or column
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());
  }

  @Test
  public void testBasicSanguineControllerPassTurn() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulatePassTurn();

    String expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting card -1
        selecting cell -1 -1
        set title: Player RED, please wait
        refresh
        refresh
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
    expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        set title: Your turn player BLUE to make a move...
        refresh
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());


    viewPlayerBlue.simulatePassTurn();

    expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting card -1
        selecting cell -1 -1
        set title: Player RED, please wait
        refresh
        refresh
        message: Game Over. Tie game!
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
    expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        set title: Your turn player BLUE to make a move...
        refresh
        selecting card -1
        selecting cell -1 -1
        message: Game Over. Tie game!
        refresh
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());
  }

  @Test
  public void testBasicSanguineControllerConfirmPlaceWithNoCardSelected() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulateSelectCell(0, 0);
    viewPlayerRed.simulateSelectCard(0);

    viewPlayerRed.simulateConfirmPlace();

    viewPlayerBlue.simulatePassTurn();

    viewPlayerRed.simulateConfirmPlace();


    String expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting cell 0 0
        refresh
        selecting card 0
        refresh
        set title: Player RED, please wait
        refresh
        selecting card -1
        selecting cell -1 -1
        refresh
        set title: Your turn player RED to make a move...
        refresh
        message: No card selected
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());

  }

  @Test
  public void testBasicSanguineControllerConfirmPlaceWithNoCardSelectedBlue() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulatePassTurn();


    viewPlayerBlue.simulateConfirmPlace();

    String expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        set title: Your turn player BLUE to make a move...
        refresh
        message: No card selected
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());
  }

  @Test
  public void testBasicSanguineControllerConfirmPlaceWithNoCellSelected() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulateSelectCell(0, 0);
    viewPlayerRed.simulateSelectCard(0);

    viewPlayerRed.simulateConfirmPlace();

    viewPlayerBlue.simulatePassTurn();

    viewPlayerRed.simulateSelectCard(1);

    viewPlayerRed.simulateConfirmPlace();


    String expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting cell 0 0
        refresh
        selecting card 0
        refresh
        set title: Player RED, please wait
        refresh
        selecting card -1
        selecting cell -1 -1
        refresh
        set title: Your turn player RED to make a move...
        refresh
        selecting card 1
        refresh
        message: No cell selected
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
  }

  @Test
  public void testBasicSanguineControllerConfirmPlaceWithNoCellSelectedBlue() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulateSelectCell(0, 0);
    viewPlayerRed.simulateSelectCard(0);

    viewPlayerRed.simulateConfirmPlace();

    viewPlayerBlue.simulateSelectCard(1);

    viewPlayerBlue.simulateConfirmPlace();


    String expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        set title: Your turn player BLUE to make a move...
        refresh
        selecting card 1
        refresh
        message: No cell selected
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());
  }


  @Test
  public void testBasicSanguineControllerTestGameOverWithRedWinner() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulateSelectCell(0, 0);
    viewPlayerRed.simulateSelectCard(0);

    viewPlayerRed.simulateConfirmPlace();

    viewPlayerBlue.simulatePassTurn();

    viewPlayerRed.simulatePassTurn();

    String expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting cell 0 0
        refresh
        selecting card 0
        refresh
        set title: Player RED, please wait
        refresh
        selecting card -1
        selecting cell -1 -1
        refresh
        set title: Your turn player RED to make a move...
        refresh
        selecting card -1
        selecting cell -1 -1
        message: Game Over. RED player wins with a score of 1
        set title: Game Over. RED player wins with a score of 1
        refresh
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());

  }

  @Test
  public void testBasicSanguineControllerTestGameOverWithBlueWinner() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulatePassTurn();
    viewPlayerBlue.simulateSelectCard(0);
    viewPlayerBlue.simulateSelectCell(0, 4);

    viewPlayerBlue.simulateConfirmPlace();
    viewPlayerRed.simulatePassTurn();
    viewPlayerBlue.simulatePassTurn();

    String expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        set title: Your turn player BLUE to make a move...
        refresh
        selecting card 0
        refresh
        selecting cell 0 4
        refresh
        set title: Player BLUE, please wait
        refresh
        selecting card -1
        selecting cell -1 -1
        refresh
        set title: Your turn player BLUE to make a move...
        refresh
        selecting card -1
        selecting cell -1 -1
        message: Game Over. BLUE player wins with a score of 1
        set title: Game Over. BLUE player wins with a score of 1
        refresh
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());

  }


  @Test
  public void testBasicSanguineControllerTestWrongCardPlacementBlue() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);

    viewPlayerRed.simulatePassTurn();
    viewPlayerBlue.simulateSelectCard(0);
    viewPlayerBlue.simulateSelectCell(0, 0);

    viewPlayerBlue.simulateConfirmPlace();
    String expectedLog = """
        visible
        set title: Player BLUE, please wait
        refresh
        set title: Your turn player BLUE to make a move...
        refresh
        selecting card 0
        refresh
        selecting cell 0 0
        refresh
        message: Cannot place card on incorrect color
        """;
    assertEquals(expectedLog, viewPlayerBlue.getLog());
  }

  @Test
  public void testBasicSanguineControllerTestWrongCardPlacementRed() {
    GuiSanguineViewMock viewPlayerRed = new GuiSanguineViewMock();
    GuiSanguineViewMock viewPlayerBlue = new GuiSanguineViewMock();

    SanguineModel model = new BasicSanguineModel(3, 5);

    GamePlayer playerRed = new HumanPlayer(Player.RED, model);
    GamePlayer playerBlue = new HumanPlayer(Player.BLUE, model);

    SanguineController redController = new BasicSanguineController(model, playerRed, viewPlayerRed);
    SanguineController blueController = new BasicSanguineController(model, playerBlue,
        viewPlayerBlue);

    List<SanguineCard> redDeck = getValidDeck(15, Player.RED);
    List<SanguineCard> blueDeck = getValidDeck(15, Player.BLUE);

    redController.playGame(model, redDeck, blueDeck, 5, false);
    blueController.playGame(model, redDeck, blueDeck, 5, false);

    model.startGame(getValidDeck(15, Player.RED),
        getValidDeck(15, Player.BLUE), 5, false);


    viewPlayerRed.simulateSelectCard(0);
    viewPlayerRed.simulateSelectCell(0, 4);

    viewPlayerRed.simulateConfirmPlace();
    String expectedLog = """
        visible
        set title: Your turn player RED to make a move...
        refresh
        selecting card 0
        refresh
        selecting cell 0 4
        refresh
        message: Cannot place card on incorrect color
        """;
    assertEquals(expectedLog, viewPlayerRed.getLog());
  }







}
