package sanguine;

import static org.junit.Assert.assertEquals;
import static sanguine.DeckManager.deckFromFile;

import java.io.File;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import sanguine.controller.SanguineConsoleController;
import sanguine.controller.SanguineController;
import sanguine.model.BasicSanguineModel;
import sanguine.model.Player;
import sanguine.model.SanguineCard;
import sanguine.model.SanguineModel;
import sanguine.view.SanguineTextualView;
import sanguine.view.SanguineView;

/**
 * Tests to see if the controller and model are working properly with one another.
 */
public class IntegrationTests {
  @Test
  public void fullGameTest() {
    String input = """
        place 2 1 1
        place 2 1 5
        place 2 1 2
        place 3 3 5
        place 5 2 1
        place 2 3 4
        place 1 1 4
        place 2 3 2
        plaec 1 3 1
        place  2 1
        place 1 2 1
        pass
        place 3 2 1
        place 3 2 2
        place 4 2 5
        place 6 3 1
        place 6 1 4
        place 3 3 3
        pass
        pass
        """;
    Readable in = new StringReader(input);
    Appendable out = new StringBuilder();

    SanguineController controller = new SanguineConsoleController(in, out);
    SanguineModel model = new BasicSanguineModel(3, 5);

    List<SanguineCard> redDeck = deckFromFile("docs" + File.separator + "example.deck",
        Player.RED);
    List<SanguineCard> blueDeck = deckFromFile("docs" + File.separator + "example.deck",
        Player.BLUE);

    controller.playGame(model, redDeck, blueDeck, 5, false);

    String expectedOutput = """
        0 1___1 0
        0 1___1 0
        0 1___1 0
        [Security 1 1, Security 1 1, Queen 1 1, Crab 1 1, Crab 1 1, Wheel 1 1]
        1 R1__1 0
        0 2___1 0
        0 1___1 0
        [Security 1 1, Security 1 1, Queen 1 1, Crab 1 1, Crab 1 1, Wheel 1 1]
        1 R1_1B 1
        0 2___2 0
        0 1___1 0
        [Security 1 1, Queen 1 1, Crab 1 1, Crab 1 1, Wheel 1 1, Flame 1 3]
        2 RR_1B 1
        0 2___2 0
        0 11__1 0
        [Security 1 1, Queen 1 1, Crab 1 1, Crab 1 1, Wheel 1 1, Flame 1 3]
        2 RR_1B 1
        0 2___3 0
        0 11_1B 1
        [Security 1 1, Crab 1 1, Crab 1 1, Wheel 1 1, Flame 1 3, Flame 1 3]
        2 RR_1B 1
        3 R___3 0
        0 21_1B 1
        [Security 1 1, Queen 1 1, Crab 1 1, Wheel 1 1, Flame 1 3, Flame 1 3]
        2 RR_2B 1
        3 R___3 0
        0 21_BB 2
        [Security 1 1, Crab 1 1, Crab 1 1, Wheel 1 1, Flame 1 3, Chocomog 1 1]
        Invalid place command arguments
        2 RR_2B 1
        3 R1__3 0
        1 3R1BB 2
        [Security 1 1, Crab 1 1, Wheel 1 1, Flame 1 3, Flame 1 3, Chocomog 1 1]
        Invalid command
        Number format error
        Invalid place command arguments
        2 RR_2B 1
        3 R1__3 0
        1 3R1BB 2
        [Security 1 1, Crab 1 1, Wheel 1 1, Flame 1 3, Chocomog 1 1, Grenade 2 1]
        Invalid place command arguments
        2 RR_2B 1
        4 RR__3 0
        1 3R1BB 2
        [Security 1 1, Crab 1 1, Wheel 1 1, Flame 1 3, Flame 1 3, Chocomog 1 1, Grenade 2 1]
        2 RR_2B 1
        4 RR__B 3
        1 3R1BB 2
        [Security 1 1, Crab 1 1, Flame 1 3, Chocomog 1 1, Grenade 2 1, Sweeper 2 2]
        2 RR_2B 1
        4 RR__B 3
        3 RR1BB 2
        [Security 1 1, Crab 1 1, Wheel 1 1, Flame 1 3, Chocomog 1 1, Grenade 2 1, Sweeper 2 2]
        2 RR_BB 2
        4 RR__B 3
        3 RR1BB 2
        [Security 1 1, Crab 1 1, Flame 1 3, Chocomog 1 1, Grenade 2 1, Sweeper 2 2]
        2 RR_BB 2
        4 RR1_B 3
        6 RRRBB 2
        [Security 1 1, Crab 1 1, Wheel 1 1, Flame 1 3, Chocomog 1 1, Sweeper 2 2, Sweeper 2 2]
        2 RR_BB 2
        4 RR1_B 3
        6 RRRBB 2
        [Security 1 1, Crab 1 1, Chocomog 1 1, Grenade 2 1, Sweeper 2 2, Quetz 2 3]
        2 RR_BB 2
        4 RR1_B 3
        6 RRRBB 2
        Red wins!
        Red - 10
        Blue - 0
        """;

    assertEquals(expectedOutput, out.toString());
  }
}
