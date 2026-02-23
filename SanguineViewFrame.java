package sanguine.view;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JSplitPane;
import sanguine.model.Player;
import sanguine.model.ReadOnlySanguineModel;

/**
 * Primary view for a game of sanguine.
 * Visualizes the full game board with cells, pawns, and cards in the top half of the screen.
 * Visualizes the current player's hand with each card and its influence, name, value, and cost
 * in the bottom half of the screen.
 */
public class SanguineViewFrame extends JFrame implements GuiSanguineView {
  private final BasicBoardPanel boardPanel;
  private final BasicHandPanel handPanel;

  /**
   * Construct a new view frame with a given read-only Sanguine model.
   *
   * @param model the read-only model for the view to read the game state from
   */
  public SanguineViewFrame(ReadOnlySanguineModel model, Player player) {
    super();
    setSize(800, 600);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    boardPanel = new BasicBoardPanel(model);
    handPanel = new BasicHandPanel(model, player);

    JSplitPane splitPane = new JSplitPane();

    setPreferredSize(new Dimension(400, 400));

    splitPane.setDividerLocation(200);
    splitPane.setOrientation(JSplitPane.VERTICAL_SPLIT);
    splitPane.setTopComponent(boardPanel);
    splitPane.setBottomComponent(handPanel);

    this.setLayout(new GridLayout());
    this.add(splitPane);

    this.pack();
  }

  @Override
  public void refresh() {
    repaint();
  }

  @Override
  public void makeVisible() {
    setVisible(true);
  }

  @Override
  public void subscribe(CardListener listener) {
    boardPanel.subscribe(listener);
    handPanel.subscribe(listener);

    this.addKeyListener(new KeyAdapter() {
      @Override
      public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
          case KeyEvent.VK_C:
            listener.handleConfirmPlace();
            break;
          case KeyEvent.VK_P:
            listener.handlePassTurn();
            break;
          default:
            break;
        }
      }
    });
  }

  @Override
  public void selectCard(int handIndex) {
    handPanel.selectCard(handIndex);
  }

  @Override
  public void selectCell(int row, int col) {
    boardPanel.selectCell(row, col);
  }

  @Override
  public void showMessage(String message) {
    JOptionPane.showMessageDialog(this, message);
  }

  @Override
  public void setTitle(String title) {
    super.setTitle(title);
  }
}
