package sanguine.view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.util.List;
import javax.swing.JPanel;
import sanguine.model.Player;
import sanguine.model.ReadOnlySanguineModel;
import sanguine.model.SanguineCard;

/**
 * This class handles the bottom half of the JFrame,
 * which are essentially the cards on the players hand.
 */
public class BasicHandPanel extends JPanel implements SanguineHandPanel {
  private ReadOnlySanguineModel model;
  private Integer selectedCard;
  private Player player;

  /**
   * Initializes the selected card(sets it to null), and sets the background to white.
   *
   * @param model si the ReadOnlyModel that handles immutable states
   */
  public BasicHandPanel(ReadOnlySanguineModel model, Player player) {
    if (model == null) {
      throw new IllegalArgumentException("model cannot be null");
    }
    this.model = model;
    this.setBackground(Color.WHITE);
    this.selectedCard = null;
    this.player = player;
  }

  @Override
  public Dimension getPreferredSize() {
    return new Dimension(800, 400);
  }

  private Dimension getPreferredLogicalSize() {
    return new Dimension(model.getHand(player).size() * 100, 100);
  }

  private AffineTransform transformLogicalToPhysical() {
    AffineTransform ret = new AffineTransform();
    Dimension preferred = getPreferredLogicalSize();
    ret.scale(getWidth() / preferred.getWidth(), getHeight() / preferred.getHeight());
    return ret;
  }

  private void drawBoardGrid(Graphics2D g2d) {
    //sets the board to black of first and makes the line thin with a width of 1
    g2d.setColor(Color.BLACK);
    g2d.setStroke(new BasicStroke(1));

    int handSize = model.getHand(player).size();

    for (int col = 0; col <= handSize; col++) {
      g2d.drawLine(col * 100, 0, col * 100, 100);
    }
  }

  private void drawCardGrid(Graphics2D g2d) {
    //sets the card grid to black of first and makes the line thin with a width of 1
    g2d.setColor(Color.BLACK);
    g2d.setStroke(new BasicStroke(1));

    for (int col = 0; col <= 5; col++) {
      g2d.drawLine(col * 20, 0, col * 20, 100);
    }
    for (int row = 0; row <= 5; row++) {
      g2d.drawLine(0, row * 20, 100, row * 20);
    }
  }

  private void drawInfluenceGrid(Graphics2D g2d, List<List<Boolean>> grid, Player color) {
    //establishes the influence grid on each of the cards
    for (int gridIndex = 0; gridIndex < grid.size(); gridIndex++) {
      List<Boolean> row = grid.get(gridIndex);
      for (int rowIndex = 0; rowIndex < row.size(); rowIndex++) {
        // Flip influence grid if blue
        boolean influence = switch (color) {
          case Player.RED -> grid.get(gridIndex).get(rowIndex);
          case Player.BLUE -> grid.get(gridIndex).get(grid.get(gridIndex).size() - 1 - rowIndex);
        };

        Color influenceColor = influence ? Color.CYAN : Color.DARK_GRAY;
        if (gridIndex == 2 && rowIndex == 2) {
          //where the card is from its position and how it would be influenced in a middle POV
          influenceColor = Color.ORANGE;
        }
        g2d.setColor(influenceColor);
        g2d.fillRect(rowIndex * 20, gridIndex * 20, 20, 20);
      }
    }
  }

  private void drawCardText(Graphics2D g2d, String cardName, int cardCost, int cardValue) {
    //handles displaying the proper card cost, name, and value on each of the cards
    g2d.setColor(Color.BLACK);
    g2d.setFont(new Font("Arial", Font.PLAIN, 10));
    g2d.drawString(cardName, 3, 10);
    g2d.drawString("Cost: %d".formatted(cardCost), 3, 20);
    g2d.drawString("Value: %d".formatted(cardValue), 3, 30);
  }

  private void drawHand(Graphics2D g2d) {
    AffineTransform oldTransform = g2d.getTransform();

    List<SanguineCard> hand = model.getHand(player);
    for (int handIndex = 0; handIndex < hand.size(); handIndex++) {
      if (!(selectedCard == null) && selectedCard == handIndex) {
        g2d.setColor(Color.CYAN);
        g2d.fillRect(0, 0, 100, 100);
      }

      SanguineCard card = hand.get(handIndex);
      //uses the drawCardText and calls it from here
      drawCardText(g2d, card.getName(), card.getPawnCost(), card.getValue());

      final AffineTransform preTransform = g2d.getTransform();
      g2d.translate(20, 35);
      g2d.scale(0.6, 0.6);

      drawInfluenceGrid(g2d, card.getGrid(), card.getColor());
      drawCardGrid(g2d);

      g2d.setTransform(preTransform);
      g2d.translate(100, 0);
    }

    g2d.setTransform(oldTransform);
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2d = (Graphics2D) g.create();
    g2d.transform(transformLogicalToPhysical());
    //sets the color in the hand panel
    g2d.setColor(player == Player.RED ? new Color(255, 160, 160) :
        new Color(125, 149, 255));
    g2d.fillRect(0, 0, model.getHand(player).size() * 100, 100);
    drawHand(g2d);
    drawBoardGrid(g2d);
  }

  private int convertClickToHandIndex(MouseEvent e) {
    int x = e.getX();

    int panelWidth = this.getWidth();

    int handSize = model.getHand(player).size();

    return handSize * x / panelWidth;
  }

  @Override
  public void subscribe(CardListener listener) {
    this.addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        listener.handleSelectCard(convertClickToHandIndex(e));
      }
    });
  }

  @Override
  public void selectCard(int handIndex) {
    if (handIndex == -1) {
      this.selectedCard = null;
      return;
    }
    this.selectedCard = handIndex;
  }
}
