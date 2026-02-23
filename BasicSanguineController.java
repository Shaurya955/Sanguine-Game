package sanguine.controller;

import java.util.List;
import sanguine.model.ModelMoveListener;
import sanguine.model.Player;
import sanguine.model.SanguineCard;
import sanguine.model.SanguineModel;
import sanguine.view.CardListener;
import sanguine.view.GuiSanguineView;

/**
 * This Type of Sanguine Controller implements the interface, but also incorpoates
 * the GUI View and uses CardListener to handle the processes.
 */

public class BasicSanguineController implements SanguineController, CardListener,
    ModelMoveListener {
  private final GuiSanguineView view;
  private final SanguineModel model;
  private final GamePlayer gamePlayer;
  private boolean playerTurn;
  private Integer selectedCardIndex;
  private Integer selectedCellRow;
  private Integer selectedCellCol;
  private boolean currentlyPlaying;

  /**
   * Constructor that intializes all the fields and has the view subcribe to the controller.
   *
   * @param view       is the GUISanguineView that the controller is going to help display.
   * @param gamePlayer is the player implementation
   * @param model      is the game model
   */

  public BasicSanguineController(SanguineModel model, GamePlayer gamePlayer, GuiSanguineView view) {
    if (view == null || gamePlayer == null || model == null) {
      throw new IllegalArgumentException("View, gamePlayer, and model cannot be null");
    }
    this.model = model;
    this.view = view;
    this.view.subscribe(this);
    this.selectedCardIndex = null;
    this.selectedCellRow = null;
    this.selectedCellCol = null;
    this.gamePlayer = gamePlayer;
    this.gamePlayer.subscribe(this);
    this.playerTurn = false;
    this.currentlyPlaying = false;
    this.model.subscribe(this);
  }

  @Override
  public void handleSelectCard(int handIndex) {
    //displays where the card is selected at

    if (!playerTurn) {
      return;
    }
    if (!model.isGameOver()) {
      if (selectedCardIndex != null && selectedCardIndex == handIndex) {
        System.out.printf("Card at index %d deselected\n", handIndex);
        selectedCardIndex = null;
        view.selectCard(-1);
        view.refresh();
        return;
      }
      System.out.printf("Card at index %d selected for %s player\n", handIndex,
          gamePlayer.getPlayer());
      selectedCardIndex = handIndex;
      view.selectCard(handIndex);
      view.refresh();
    }
  }

  @Override
  public void handleSelectCell(int boardX, int boardY) {
    // Handles where the card is being placed on the board based on the coordinates
    if (!playerTurn) {
      return;
    }
    if (!model.isGameOver()) {
      if (selectedCellRow != null && selectedCellCol != null
          && selectedCellRow == boardY && selectedCellCol == boardX) {
        System.out.printf("Cell at %d, %d deselected\n", boardX, boardY);
        selectedCellRow = null;
        selectedCellCol = null;
        view.selectCell(-1, -1);
        view.refresh();
        return;
      }
      System.out.printf("Cell selected at %d, %d\n", boardX, boardY);
      selectedCellRow = boardY;
      selectedCellCol = boardX;
      view.selectCell(boardY, boardX);
      view.refresh();
    }
  }

  @Override
  public void handleConfirmPlace() {
    // Handles the process of placing the card on the board then drawing a card after
    if (!playerTurn) {
      return;
    }
    if (!model.isGameOver()) {
      if (selectedCardIndex == null) {
        view.showMessage("No card selected");
        return;
      }
      if (selectedCellRow == null || selectedCellCol == null) {
        view.showMessage("No cell selected");
        return;
      }
      try {
        Player currentPlayer = gamePlayer.getPlayer();
        System.out.printf("%s player confirmed place at %d, %d\n", currentPlayer,
            selectedCellCol, selectedCellRow);
        currentlyPlaying = false;
        model.placeCard(selectedCardIndex, selectedCellRow, selectedCellCol);

        // Deselects the card and cell after placing
        selectedCardIndex = null;
        selectedCellRow = null;
        selectedCellCol = null;
        view.selectCard(-1);
        view.selectCell(-1, -1);
      } catch (IllegalArgumentException e) {
        view.showMessage(e.getMessage());
        return;
      }
      view.refresh();
    }
  }

  @Override
  public void handlePassTurn() {
    if (!playerTurn) {
      return;
    }
    if (!model.isGameOver()) {
      // Deselects the card and cell after passing turn
      selectedCardIndex = null;
      selectedCellRow = null;
      selectedCellCol = null;
      view.selectCard(-1);
      view.selectCell(-1, -1);

      currentlyPlaying = false;
      System.out.printf("%s passed their turn\n", gamePlayer.getPlayer());
      model.passTurn();
    }
    view.refresh();
  }

  @Override
  public void playerTurn(Player player) {
    playerTurn = (gamePlayer.getPlayer() == player);
  }

  @Override
  public void playMove() {
    if (model.isGameOver()) {
      return;
    }
    if (playerTurn) {
      if (currentlyPlaying) {
        view.refresh();
      } else {
        view.setTitle("Your turn player " + gamePlayer.getPlayer() + " to make a move...");
        currentlyPlaying = true;
        try {
          model.drawCard();
        } catch (IllegalStateException e) {
          view.showMessage(e.getMessage());
        }
        gamePlayer.play(model);
      }
    } else {
      view.setTitle("Player " + gamePlayer.getPlayer() + ", please wait");
    }

    view.refresh();
  }

  @Override
  public void handleGameOver() {
    if (model.getWinner() == null) {
      view.showMessage("Game Over. Tie game!");
    } else {
      view.showMessage("Game Over. " + model.getWinner().toString()
          + " player wins with a score of " + model.getTotalScores().get(model.getWinner()));
      view.setTitle("Game Over. " + model.getWinner().toString()
          + " player wins with a score of " + model.getTotalScores().get(model.getWinner()));
    }
  }

  @Override
  public void playGame(SanguineModel model, List<SanguineCard> redDeck, List<SanguineCard> blueDeck,
                       int numCardsDealt, boolean shuffle) {
    view.makeVisible();
  }
}

