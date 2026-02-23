package sanguine.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import sanguine.view.CardListener;


/**
 * This is a model for a Basic variation of Sanguine.
 * Based on our classes we previously made, we have the board we will be
 * using for the implementation and a new Player object that tracks whose players
 * turn it is.
 * The two map fields-drawPiles and hands-have the same elements as for both players.
 * DrawPiles give the Player and the list of cards they have in their drawPile
 * Hands give the Player and the List of cards they have in their hand.
 * The boolean gameStarted checks tracks if the game has started or not,
 * The consecutivePasses sees if the passes are consecutive (must be equal to two)
 */
public class BasicSanguineModel implements SanguineModel {
  private final SanguineBoard board;  // Invariant: The height and width of the board never change
  // The future methods ensure this as the width and height or only returned, not modified
  private Map<Player, List<SanguineCard>> drawPiles;
  private Map<Player, List<SanguineCard>> hands;
  private Player currentPlayer;  //INVARIANT: currentPlayer is not null
  private boolean gameStarted;
  private int consecutivePasses; //INVARIANT: consecutivePasses >= 0
  private final List<ModelMoveListener> subscribers;

  /**
   * Constructs a new Sanguine model.
   * This construction does not automatically start the game.
   *
   * @param height height (#rows) of the board
   * @param width  width (#columns) of the board
   */
  public BasicSanguineModel(int height, int width) {
    //establishes the height and width so it never changes throughout the implementation
    board = new BasicSanguineBoard(height, width);

    gameStarted = false;

    this.subscribers = new ArrayList<>();
  }

  /**
   * Allows the controller to subcribe to player actions in this implementation.
   *
   * @param listener is the controller this method is passing in
   */
  public void subscribe(ModelMoveListener listener) {
    subscribers.add(listener);
  }

  private void alertPlayer(Player player) {
    for (ModelMoveListener listener : subscribers) {
      listener.playerTurn(player);
    }
    for (ModelMoveListener listener : subscribers) {
      listener.playMove();
    }
  }

  /**
   * This helper method makes sure in one deck, where are not more than two of the same card.
   *
   * @param cards represents the list of cards the method checks
   * @throws IllegalArgumentException if there are more than two of the same card
   */

  private void verifyCardDuplicates(List<SanguineCard> cards) throws IllegalArgumentException {
    Map<SanguineCard, Integer> cardCounts = new HashMap<>();
    for (SanguineCard card : cards) {
      int cardCount = cardCounts.getOrDefault(card, 0) + 1;

      if (cardCount > 2) {
        throw new IllegalArgumentException(
            "Can't have more than 2 of the same cards in the one deck"
        );
      }
      cardCounts.put(card, cardCount);
    }
  }

  @Override
  public void startGame(List<SanguineCard> redDeck, List<SanguineCard> blueDeck, int numCardsDealt,
                        boolean shuffle) throws IllegalArgumentException, IllegalStateException {
    if (redDeck == null || blueDeck == null) {
      throw new IllegalArgumentException("Deck cannot be null");
    }
    int expectedNumCards = board.getHeight() * board.getWidth();
    if (redDeck.size() < expectedNumCards) {
      throw new IllegalArgumentException("Red deck must have " + expectedNumCards
          + " or more cards");
    }
    if (blueDeck.size() < expectedNumCards) {
      throw new IllegalArgumentException("Blue deck must have " + expectedNumCards
          + " or more cards");
    }
    if (numCardsDealt > expectedNumCards / 3) {
      throw new IllegalArgumentException(
          "numCardsDealt cannot be greater than a third of the deck size"
      );
    }
    if (gameStarted) {
      throw new IllegalStateException("Game has already started");
    }
    currentPlayer = Player.RED; //sets the current Player to red
    consecutivePasses = 0;
    verifyCardDuplicates(redDeck);
    verifyCardDuplicates(blueDeck);
    List<SanguineCard> newRedDeck = new ArrayList<>(redDeck);
    List<SanguineCard> newBlueDeck = new ArrayList<>(blueDeck); //copy of both decks
    drawPiles = new HashMap<>();
    drawPiles.put(Player.RED, newRedDeck);
    drawPiles.put(Player.BLUE, newBlueDeck);  //Creates the drawPiles for both

    // Shuffle decks
    if (shuffle) {
      Collections.shuffle(newRedDeck);
      Collections.shuffle(newBlueDeck);
    }
    // Deal numCardsDealt cards to each hand
    hands = new HashMap<>();
    hands.put(Player.RED, new ArrayList<>());
    hands.put(Player.BLUE, new ArrayList<>());
    for (int numCard = 0; numCard < numCardsDealt; numCard++) {
      hands.get(Player.RED).add(newRedDeck.removeFirst());
      hands.get(Player.BLUE).add(newBlueDeck.removeFirst());
    }
    gameStarted = true; //with everything set up, this makes the game officially start
    alertPlayer(currentPlayer);
  }

  @Override
  public boolean isGameOver() {
    //throws an ISE if the game has not started
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }
    //sees if the consecutivePasses are greater than or equal to 2
    return (consecutivePasses >= 2);
  }

  @Override
  public void passTurn() {
    //throws an ISE if game has not started
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }
    //sets current player to opponent
    currentPlayer = currentPlayer.playerOpponent();
    //iterates the consecutivePasses
    consecutivePasses++;
    if (isGameOver()) {
      for (ModelMoveListener listener : subscribers) {
        listener.handleGameOver();
      }
    } else {
      alertPlayer(currentPlayer);
    }
  }

  @Override
  public Player getCurrentPlayer() {
    //throws an ISE if game has not started
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }
    //returns and gets the current player
    return this.currentPlayer;
  }

  @Override
  public void placeCard(int cardIndex, int row, int col) throws IllegalArgumentException {
    //throws an ISE if game has not started
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }
    //gets the cards of the current player in their hand
    List<SanguineCard> hand = hands.get(currentPlayer);
    if (cardIndex > hand.size() - 1 || cardIndex < 0) {
      throw new IllegalArgumentException("Invalid card index");
    }
    //gets a specific card based on the index and adds it to the board
    SanguineCard card = hand.get(cardIndex);
    board.addCard(card, row, col);
    //as a result, it is removed from hand
    hand.remove(card);
    currentPlayer = currentPlayer.playerOpponent();
    //resets the consecutivePasses to 0
    consecutivePasses = 0;
    alertPlayer(currentPlayer);
  }

  @Override
  public int getRows() {
    return board.getHeight();
  }

  @Override
  public int getCols() {
    return board.getWidth();
  }

  @Override
  public void drawCard() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }
    if (drawPiles.get(currentPlayer).isEmpty()) {
      throw new IllegalStateException("Draw pile is empty");
    }
    //adds a card from the draw pile into the players hand
    hands.get(currentPlayer).add(drawPiles.get(currentPlayer).removeFirst());
  }

  @Override
  public List<SanguineCard> getHand() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }
    //gets the cards that are currently in the players hand
    return new ArrayList<>(hands.get(currentPlayer));
  }

  @Override
  public List<SanguineCard> getHand(Player player) {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }

    return new ArrayList<>(hands.get(player));
  }

  @Override
  public Player getWinner() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }
    //Based off the scores, we set up a map for each player
    Map<Player, Integer> totalScores = getTotalScores();
    int highestScore = 0;
    Player bestPlayer = null;
    boolean isDraw = false;
    //finds the higher score by iterating through the map
    for (Player player : totalScores.keySet()) {
      if (totalScores.get(player) > highestScore) {
        bestPlayer = player;
        highestScore = totalScores.get(player);
        isDraw = false;
      } else if (totalScores.get(player) == highestScore) {
        //checks for tie
        isDraw = true;
      }
    }
    if (isDraw) {
      return null;
    }
    return bestPlayer;
  }

  /**
   * This helper method gets the players scores in each row.
   *
   * @param player is whose scores we are returning
   * @return the list of scores of the player
   * @throws IllegalStateException if the game has not started
   */
  private List<Integer> getSinglePlayerScores(Player player) throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }

    List<Integer> scoreList = new ArrayList<>(board.getHeight());
    //Goes through the board and gets the values in each row
    for (int heightIndex = 0; heightIndex < board.getHeight(); heightIndex++) {
      int rowScore = 0;
      for (int widthIndex = 0; widthIndex < board.getWidth(); widthIndex++) {
        SanguineCard card = board.getCard(heightIndex, widthIndex);
        if (card != null && card.getColor() == player) {
          rowScore += card.getValue();
        }
      }
      scoreList.add(rowScore);
    }
    //returns a list of the players scores in each row
    return scoreList;
  }

  @Override
  public Map<Player, List<Integer>> getPlayerScores() {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }
    //presents both players and their individual scores
    Map<Player, List<Integer>> playerScores = new HashMap<>();
    playerScores.put(Player.RED, getSinglePlayerScores(Player.RED));
    playerScores.put(Player.BLUE, getSinglePlayerScores(Player.BLUE));
    return playerScores;
  }

  @Override
  public Map<Player, Integer> getTotalScores() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started");
    }
    Map<Player, List<Integer>> allPlayerScores = getPlayerScores();
    List<Integer> redScores = allPlayerScores.get(Player.RED);
    List<Integer> blueScores = allPlayerScores.get(Player.BLUE);
    Map<Player, Integer> totalScores = new HashMap<>();
    totalScores.put(Player.RED, 0);
    totalScores.put(Player.BLUE, 0);

    for (int scoreIndex = 0; scoreIndex < redScores.size(); scoreIndex++) {
      int redScore = redScores.get(scoreIndex);
      int blueScore = blueScores.get(scoreIndex);
      //for each row, checks which score is greater before adding it to the total score
      if (redScore > blueScore) {
        totalScores.put(Player.RED,
            totalScores.get(Player.RED) + redScore);
      } else if (blueScore > redScore) {
        totalScores.put(Player.BLUE,
            totalScores.get(Player.BLUE) + blueScore);
      }
    }
    return totalScores;
  }

  @Override
  public int getPawns(int row, int col) {
    return board.getPawns(row, col);
  }

  @Override
  public SanguineCard getCard(int row, int col) {
    return board.getCard(row, col);
  }

  @Override
  public Player getPawnColor(int row, int col) {
    return board.getPawnColor(row, col);
  }

  @Override
  public SanguineBoard getBoardCopy() {
    return this.board.copy();
  }
}
