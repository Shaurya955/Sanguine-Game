package sanguine;

import static sanguine.DeckManager.deckFromFile;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import sanguine.controller.SanguineConsoleController;
import sanguine.controller.SanguineController;
import sanguine.model.BasicSanguineCard;
import sanguine.model.BasicSanguineModel;
import sanguine.model.Player;
import sanguine.model.SanguineCard;
import sanguine.model.SanguineModel;

/**
 * Handles running a game of Sanguine in the console.
 * This compiles all three elements - the textual view, the model, and controller
 */
public class Sanguine {
  /**
   * Runs a simple game of Sanguine in the console.
   *
   * @param args file path for the deck being used
   */
  public static void main(String[] args) {
    String deckFilePath;
    try {
      deckFilePath = args[0];
    } catch (IndexOutOfBoundsException e) {
      System.out.println("No file path provided");
      return;
    }
    List<SanguineCard> redDeck = deckFromFile(deckFilePath, Player.RED);
    List<SanguineCard> blueDeck = deckFromFile(deckFilePath, Player.BLUE);
    //Uses an InputStreamReader to make system.in work with a Readable
    SanguineController controller = new SanguineConsoleController(new InputStreamReader(System.in),
        System.out);
    SanguineModel model = new BasicSanguineModel(3, 5);
    //Controller runs the game
    controller.playGame(model, redDeck, blueDeck, 5, false);
  }
}
