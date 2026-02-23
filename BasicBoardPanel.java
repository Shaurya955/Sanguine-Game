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
import java.util.Map;
import javax.swing.JPanel;
import sanguine.model.Player;
import sanguine.model.ReadOnlySanguineModel;
import sanguine.model.SanguineBoard;
import sanguine.model.SanguineCard;

/**
 * This class handles the top half on the JFrame, which is the entire board that the players
 * are placing cards and playing on.
 */

public class BasicBoardPanel extends JPanel implements SanguineBoardPanel {
  private ReadOnlySanguineModel model;
  private final int boardWidth;
  private final int boardHeight;

  private Posn selectedCell;

  /**
   * Initializes the board width and board height by using the ReadOnlyModel and
   * sets the background to gray.
   *
   * @param model which is used for ReadOnly model
   */
  public BasicBoardPanel(ReadOnlySanguineModel model) {
    if (model == null) {
      throw new IllegalArgumentException("model cannot be null");
    }
    this.model = model;

    boardWidth = model.getCols();
    boardHeight = model.getRows();

    this.setBackground(Color.LIGHT_GRAY);
    selectedCell = null;
  }

  private static class Posn {
    public int posX;
    public int posY;

    public Posn(int x, int y) {
      this.posX = x;
      this.posY = y;
    }
  }

  @Override
  public Dimension getPreferredSize() {
    return new Dimension(800, 400);
  }

  private Dimension getPreferredLogicalSize() {
    return new Dimension((boardWidth + 2) * 10, boardHeight * 10);
  }

  private AffineTransform transformLogicalToPhysical() {
    AffineTransform ret = new AffineTransform();
    Dimension preferred = getPreferredLogicalSize();
    ret.scale(getWidth() / preferred.getWidth(), getHeight() / preferred.getHeight());
    return ret;
  }

  private void drawBoardGrid(Graphics2D g2d) {
    //draws the vertical and horizontal lines on the board
    g2d.setColor(Color.BLACK);
    g2d.setStroke(new BasicStroke(1));

    for (int col = 1; col < boardWidth + 2; col++) {
      g2d.drawLine(col * 10, 0, col * 10, boardHeight * 10);
    }
    for (int row = 0; row < boardHeight + 1; row++) {
      g2d.drawLine(10, row * 10, (boardWidth + 1) * 10, row * 10);
    }
  }

  private void drawCard(int row, int col, SanguineCard card, Graphics2D g2d) {
    g2d.setColor(card.getColor() == Player.RED ? Color.RED : Color.BLUE);
    g2d.fillRect(col * 10 + 10, row * 10, 10, 10);

    g2d.setColor(Color.BLACK);
    g2d.setFont(new Font("Arial", Font.PLAIN, 5));
    g2d.drawString("%d".formatted(card.getValue()), col * 10 + 14, row * 10 + 7);
  }

  private void drawPawns(int row, int col, int pawnCount, Player color, Graphics2D g2d) {
    g2d.setColor(color == Player.RED ? Color.RED : Color.BLUE);
    //draws the pawns in the proper places in each cell
    //fillOval is based on the pawncount
    switch (pawnCount) {
      case 1:
        g2d.fillOval(col * 10 + 4, row * 10 + 4, 2, 2);
        break;
      case 2:
        g2d.fillOval(col * 10 + 1, row * 10 + 4, 2, 2);
        g2d.fillOval(col * 10 + 7, row * 10 + 4, 2, 2);
        break;
      case 3:
        g2d.fillOval(col * 10 + 1, row * 10 + 1, 2, 2);
        g2d.fillOval(col * 10 + 7, row * 10 + 1, 2, 2);
        g2d.fillOval(col * 10 + 4, row * 10 + 7, 2, 2);
        break;
      default:
        break;
    }
  }

  private void drawScores(Graphics2D g2d) {
    Map<Player, List<Integer>> scores = model.getPlayerScores();

    List<Integer> redScores = scores.get(Player.RED);
    List<Integer> blueScores = scores.get(Player.BLUE);

    g2d.setColor(Color.BLACK);
    g2d.setFont(new Font("Arial", Font.PLAIN, 5));

    for (int row = 0; row < boardHeight; row++) {
      int redScore = redScores.get(row);
      int blueScore = blueScores.get(row);

      if (redScore > blueScore) {
        g2d.setColor(Color.RED);
        g2d.fillOval(2, row * 10 + 2, 6, 6);
        g2d.setColor(Color.BLACK);
      } else if (redScore < blueScore) {
        g2d.setColor(Color.BLUE);
        g2d.fillOval(10 * (boardWidth + 1) + 2, row * 10 + 2, 6, 6);
        g2d.setColor(Color.BLACK);
      }

      g2d.drawString("%d".formatted(redScore), 4, row * 10 + 7);
      g2d.drawString("%d".formatted(blueScore), 4 + 10 * (boardWidth + 1), row * 10 + 7);
    }
  }

  private void drawSpaces(Graphics2D g2d) {
    for (int row = 0; row < boardHeight; row++) {
      for (int col = 0; col < boardWidth; col++) {
        SanguineCard card = model.getCard(row, col);
        Player pawnColor = model.getPawnColor(row, col);
        int pawns = model.getPawns(row, col);
        if (card == null && selectedCell != null) {
          // row == row and col == col -> cell selected
          if (selectedCell.posX == col && selectedCell.posY == row) {
            g2d.setColor(Color.CYAN);
            g2d.fillRect(col * 10 + 10, row * 10, 10, 10);
          }
        }

        if (card != null) {
          drawCard(row, col, card, g2d);
        } else if (pawnColor != null) {
          drawPawns(row, col + 1, pawns, pawnColor, g2d);
        }
      }
    }
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2d = (Graphics2D) g.create();
    g2d.transform(transformLogicalToPhysical());
    //paints the entire board dark gray
    g2d.setColor(Color.DARK_GRAY);
    g2d.fillRect(10, 0, boardWidth * 10, boardHeight * 10);

    drawSpaces(g2d);
    drawScores(g2d);
    drawBoardGrid(g2d);
  }

  private Posn convertClickToBoardCoordinates(MouseEvent e) {
    int x = e.getX();
    int y = e.getY();

    int panelWidth = this.getWidth();
    int panelHeight = this.getHeight();
    //Based on the JFrame, it converts the coordinates of that to how we see the board panel
    int boardX = (boardWidth + 2) * x / panelWidth;
    int boardY = boardHeight * y / panelHeight;

    return new Posn(boardX, boardY);
  }

  @Override
  public void subscribe(CardListener listener) {
    this.addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        Posn boardPosition = convertClickToBoardCoordinates(e);
        int posX = boardPosition.posX - 1;
        int posY = boardPosition.posY;

        if (posX < 0 || posX > boardWidth - 1) {
          return;
        }
        listener.handleSelectCell(posX, posY);
      }
    });
  }

  @Override
  public void selectCell(int row, int col) {
    if (row == -1 || col == -1) {
      this.selectedCell = null;
      return;
    }
    this.selectedCell = new Posn(col, row);
  }
}
