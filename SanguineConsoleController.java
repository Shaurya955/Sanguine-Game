package sanguine.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import sanguine.model.Player;
import sanguine.model.SanguineCard;
import sanguine.model.SanguineModel;
import sanguine.view.SanguineTextualView;
import sanguine.view.SanguineView;

/**
 * Controller that uses the console to run a game of Sanguine.
 * From here, it calls the proper method from the model based on user inputs.
 */
public class SanguineConsoleController implements SanguineController {
  private final Appendable out;
  private final Scanner scan;
  private final SanguineView view;

  /**
   * Creates the controller to read from in and print to out.
   *
   * @param in  input source
   * @param out output destination
   * @throws IllegalArgumentException if in or out are null
   */
  public SanguineConsoleController(Readable in, Appendable out) {
    if (in == null || out == null) {
      throw new IllegalArgumentException("Readable or Appendable can't be null");
    }
    this.out = out;
    scan = new Scanner(in);
    view = new SanguineTextualView(out);
  }

  /**
   * This helper method makes sure the message is appended properly.
   * and catches any IO Exceptions.
   *
   * @param message is the message the program will display
   */
  private void safeAppend(String message) {
    try {
      out.append(message);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * This handles the commands the user inputs and calls the proper methods in the model.
   *
   * @param scan  is what is used to check what the user inputs
   * @param model is the model the method uses
   */
  private void interpretCommand(Scanner scan, SanguineModel model) {
    String[] command = scan.nextLine().split(" ");
    //tracks if the command is improper
    boolean commandFailed = false;
    switch (command[0]) {
      case "help":
        safeAppend("""
            Commands:
              pass
              place
            """);
        commandFailed = true;
        break;
      case "pass":
        model.passTurn();
        break;
      case "place":
        if (command.length < 4) {
          safeAppend("Invalid place command arguments\n");
          commandFailed = true;
          break;
        }
        int cardIndex;
        int cardRow;
        int cardCol;
        try {
          cardIndex = Integer.parseInt(command[1]) - 1;
          cardRow = Integer.parseInt(command[2]) - 1;
          cardCol = Integer.parseInt(command[3]) - 1;
        } catch (NumberFormatException e) {
          safeAppend("Number format error\n");
          commandFailed = true;
          break;
        }
        try {
          model.placeCard(cardIndex, cardRow, cardCol);
        } catch (IllegalArgumentException e) {
          safeAppend("Invalid place command arguments\n");
          commandFailed = true;
          break;
        }
        break;
      default:
        safeAppend("Invalid command\n");
        commandFailed = true;
    }
    if (commandFailed) {
      interpretCommand(scan, model);
    }
  }

  @Override
  public void playGame(SanguineModel model, List<SanguineCard> redDeck, List<SanguineCard> blueDeck,
                       int numCardsDealt, boolean shuffle) {
    //calls start game
    model.startGame(redDeck, blueDeck, numCardsDealt,
        shuffle);
    while (!model.isGameOver()) {
      //card is always drawn
      model.drawCard();

      view.display(model.getBoardCopy(), model.getPlayerScores());
      view.displayHand(model.getHand());

      interpretCommand(scan, model);
    }
    //displays the view
    view.display(model.getBoardCopy(), model.getPlayerScores());
    StringBuilder winMessage = new StringBuilder();
    Player winner = model.getWinner();
    //presents the winner
    switch (winner) {
      case RED -> winMessage.append("Red wins!\n");
      case BLUE -> winMessage.append("Blue wins!\n");
      case null -> winMessage.append("Tie game!\n");
    }
    Map<Player, Integer> totalScores = model.getTotalScores();
    winMessage.append(String.format("Red - %d\n", totalScores.get(Player.RED)));
    winMessage.append(String.format("Blue - %d\n", totalScores.get(Player.BLUE)));

    safeAppend(winMessage.toString());
  }
}
