package sanguine;

import static sanguine.DeckManager.deckFromFile;

import java.util.List;
import sanguine.controller.AiPlayer;
import sanguine.controller.BasicSanguineController;
import sanguine.controller.GamePlayer;
import sanguine.controller.HumanPlayer;
import sanguine.controller.SanguineController;
import sanguine.model.BasicSanguineModel;
import sanguine.model.Player;
import sanguine.model.ReadOnlySanguineModelAdapter;
import sanguine.model.SanguineCard;
import sanguine.model.SanguineModel;
import sanguine.strategies.ControlBoard;
import sanguine.strategies.FillFirst;
import sanguine.strategies.MaximizeRowScore;
import sanguine.view.GuiSanguineView;
import sanguine.view.SanguineViewFrame;

/**
 * Like the console main class of Sanguine, this runs the game in a proper display
 * based on the proper file path of the that args takes in.
 * Unlike the console main Sanguine, this main allows for a full view to pop up so
 * the user can have a proper experience
 */
public class SanguineGui {
  private static GamePlayer interpretPlayer(String playerType, Player color, SanguineModel model) {
    return switch (playerType) {
      case "human" -> new HumanPlayer(color, model);
      case "fillFirst" -> new AiPlayer(color, new FillFirst(), model);
      case "maximizeRowScore" -> new AiPlayer(color, new MaximizeRowScore(), model);
      case "controlBoard" -> new AiPlayer(color, new ControlBoard(), model);
      default -> throw new IllegalArgumentException("Invalid player type: " + playerType);
    };
  }

  /**
   * Runs the GUI view of Sanguine and takes in the arguments for red and blue players.
   *
   * @param args is the list of String arguments that initialize the game:
   *             - the number of rows on the board
   *             - the number of columns on the board
   *             - the path to the file for Red's deck
   *             - the path to the file for Blue's deck
   *             - the red strategy type
   *             - the blue strategy type
   *             Ex: 3 5 docs/our3x5.deck docs/example.deck human fillFirst
   */
  public static void main(String[] args) {
    if (args.length != 6) {
      System.out.println("To run the game of sanguine, you need to pass 6 arguments.");
      return;
    }

    int numRows = Integer.parseInt(args[0]);
    int numCols = Integer.parseInt(args[1]);

    String redDeckPath = args[2];
    String blueDeckPath = args[3];

    List<SanguineCard> redDeck = deckFromFile(redDeckPath, Player.RED);
    List<SanguineCard> blueDeck = deckFromFile(blueDeckPath, Player.BLUE);

    SanguineModel model = new BasicSanguineModel(numRows, numCols);
    ReadOnlySanguineModelAdapter modelAdapter = new ReadOnlySanguineModelAdapter(model);
    GuiSanguineView viewPlayer1 = new SanguineViewFrame(modelAdapter, Player.RED);
    GuiSanguineView viewPlayer2 = new SanguineViewFrame(modelAdapter, Player.BLUE);

    GamePlayer player1 = interpretPlayer(args[4], Player.RED, model);
    GamePlayer player2 = interpretPlayer(args[5], Player.BLUE, model);

    SanguineController controller1 = new BasicSanguineController(model, player1, viewPlayer1);
    SanguineController controller2 = new BasicSanguineController(model, player2, viewPlayer2);
    controller1.playGame(model, redDeck, blueDeck, 5, false);
    controller2.playGame(model, redDeck, blueDeck, 5, false);
    model.startGame(redDeck, blueDeck, 5, false);
  }
}
