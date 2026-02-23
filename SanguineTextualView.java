package sanguine.view;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import sanguine.model.Player;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineCard;

/**
 * Textual view for the Sanguine game that outputs to an appendable.
 * This is mainly a simple textual view based on prior classes
 */
public class SanguineTextualView implements SanguineView {
  private final Appendable out; //Invariant: Out cannot be null-
  // throws IAE in the constructor if it is

  /**
   * Constructs a new textual view for Sanguine.
   *
   * @param out the appendable for which the display of the game is appended to
   */
  public SanguineTextualView(Appendable out) {
    //throws IAE if output is null
    if (out == null) {
      throw new IllegalArgumentException("Input or output cannot be null");
    }
    this.out = out;
  }

  @Override
  public void displayHand(List<SanguineCard> hand) {
    StringBuilder str = new StringBuilder();
    //The hand display starts with a bracket, which prepares to show the cards
    str.append("[");
    //Gets the proper features of the card accordingly
    for (int handIndex = 0; handIndex < hand.size(); handIndex++) {
      SanguineCard card = hand.get(handIndex);
      str.append(card.getName());
      str.append(" ");
      str.append(card.getPawnCost());
      str.append(" ");
      str.append(card.getValue());
      if (handIndex != hand.size() - 1) {
        str.append(", ");
      }
    }
    //closes the display
    str.append("]\n");

    try {
      out.append(str.toString());
    } catch (IOException e) {
      throw new IllegalStateException("Append failed");
    }
  }

  @Override
  public void display(SanguineBoard board, Map<Player, List<Integer>> playerScores) {
    StringBuilder str = new StringBuilder();
    //starts with the red row scores going down(as it starts from far left)
    for (int heightIndex = 0; heightIndex < board.getHeight(); heightIndex++) {
      int redRowScore = playerScores.get(Player.RED).get(heightIndex);
      str.append(redRowScore);
      str.append(" ");

      for (int widthIndex = 0; widthIndex < board.getWidth(); widthIndex++) {
        SanguineCard card = board.getCard(heightIndex, widthIndex);
        int pawnCount = board.getPawns(heightIndex, widthIndex);
        //Sets up if the card is not null it appends its color to be "R" or "B"
        if (card != null) {
          str.append(card.getColor().getType());
        } else if (pawnCount > 0) {
          str.append(pawnCount);
        } else {
          str.append("_");
        }
      }
      str.append(" ");
      int blueRowScore = playerScores.get(Player.BLUE).get(heightIndex);
      str.append(blueRowScore);
      str.append("\n");
    }

    try {
      out.append(str.toString());
    } catch (IOException e) {
      throw new IllegalStateException("Append failed");
    }
  }
}
