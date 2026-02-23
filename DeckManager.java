package sanguine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import sanguine.model.BasicSanguineCard;
import sanguine.model.Player;
import sanguine.model.SanguineCard;

/**
 * Manages the files that store the deck configurations for Sanguine.
 */
public class DeckManager {
  private static List<Boolean> getInfluenceRow(String line, int sublineNum) throws IOException {
    String[] splitLines = line.split("");

    // Ensure there is a C at the center of the card (2,2)
    if (sublineNum == 3) {
      if (!splitLines[2].equals("C")) {
        throw new IOException("Deck format error; Card missing center C");
      }
    }

    List<Boolean> influenceRow = new ArrayList<>();
    for (String symbol : splitLines) {
      boolean hasInfluence = symbol.equals("I");
      influenceRow.add(hasInfluence);
    }
    return influenceRow;
  }

  /**
   * Load a deck for the game of Sanguine.
   *
   * @param filePath the filepath for the deck to be read from
   * @param player the player whose deck is being read
   * @return deck of cards with assigned value and configuration based on the file configuration
   */
  public static List<SanguineCard> deckFromFile(String filePath, Player player) {
    try {
      List<String> lines = Files.readAllLines(Paths.get(filePath));

      List<SanguineCard> cards = new ArrayList<>();
      //all the properties of the card are set to null first
      String cardName = null;
      Integer cardCost = null;
      Integer cardValue = null;
      List<List<Boolean>> influenceGrid = new ArrayList<>();

      int sublineNum = 0;
      for (String line : lines) {
        if (sublineNum == 0) {   // first info line of deck
          String[] cardInfo = line.split(" ");
          cardName = cardInfo[0]; // card name is the first element
          cardCost = Integer.parseInt(cardInfo[1]);
          cardValue = Integer.parseInt(cardInfo[2]);
        } else {
          List<Boolean> influenceRow = getInfluenceRow(line, sublineNum);
          influenceGrid.add(influenceRow);
        }

        if (sublineNum == 5) { // done reading card
          SanguineCard cardToAdd = new BasicSanguineCard(cardName, cardCost, cardValue,
              influenceGrid, player);
          cards.add(cardToAdd);
          //from here, everything else gets reassigned back to initial state
          cardName = null;
          cardCost = null;
          cardValue = null;
          influenceGrid = new ArrayList<>();
          sublineNum = 0;
          continue;
        }
        sublineNum++;
      }
      return cards;
    } catch (IOException e) {
      System.out.println("File not found");
    }
    return null;
  }
}
