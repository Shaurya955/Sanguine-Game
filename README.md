# Assignment 7


# Sanguine

Sanguine is a simplified variation of the card game "Queen's Blood" from Final Fantasy VII Rebirth.
This codebase implements the game using a Model-View-Controller configuration, and allows two players to run through an
entire standard game.

## Overview

This codebase creates interfaces and implementations to allow for the control and execution of games of Sanguine.

An assumption is that the developers implementing out code are knowledgeable about the rules of Sanguine.
These developers should also know how to implement and use the Model-View-Controller design architecture.

The interfaces provided in this codebase allow for extensive extensibility.
The `SanguineView` type not only works with our textual implementation,
`SanguineTextualView`,
but also allows for other types of views to implement it, such as a GUI view.

While our implementation of `SanguineCard`, `BasicSanguineCard`, enforces that the influence grid is 5x5 and pawns <= 3,
this could be modified in a separate class that extends `SanguineCard` to enable different rules.

In our implementation of `SanguineModel`, `BasicSanguineModel`, the board width must be odd, but this can be modified
along with many other core gameplay rules through a new class extending `SanguineModel`.

Something that cannot be modified with custom implementation is the type or number of players in the game. We have
explicitly defined a `Player` enum that functions with only 2 players, `RED` and `BLUE`,


## Quick start

A code snippet the user can start with is a simple program similar to how the controller and model function in Main.

Since this is a standard 3 x 5 board, the user can properly envision the board based on the BasicSanguineModel
parameters.

From here, they can also see how any decks could be read from a file path.
They can also understand the way it runs with the controller calling the `playGame` method.

```java
List<SanguineCard> redDeck = deckFromFile(deckFilePath, Player.RED);
List<SanguineCard> blueDeck = deckFromFile(deckFilePath, Player.BLUE);
//Uses an InputStreamReader to make System.in work with a Readable
SanguineController controller = new SanguineConsoleController(new InputStreamReader(System.in), System.out);
SanguineModel model = new BasicSanguineModel(3, 5);
//Controller runs the game
controller.playGame(model, redDeck, blueDeck, 5, false);
```

## Key components

`SanguineConsoleController` calls the proper methods from the model based on user inputs provided through the console.
While the game is not over, it captures the user's moves and displays the appropriate outputs.
The game is declared as being over when both users pass consecutively.
This controller drives the control flow of our system, delegating to the model and the view.

`BasicSanguineModel` implements methods needed for the variation of the game.
When the game is running: we need to take the following actions:
- The game starts
- Track when the game is over
- Track consecutive passes
- Track whose turn it is
- Know how many rows and columns there are
- Ability for a player to place a card
- Ability for a player to draw a card
- Evaluate the scores of each player
- Evaluate who the winner is

Unlike subcomponents like the board, card, and player classes, the model focuses more on the game as a whole.
The model is driven by our controller, simply executing orders and evaluating game logic.

`SanguineTextualView` uses the subcomponents of the game to display a simple view of
the board based on the current game state when the controller calls it.
This view displays the board as well as the current scores of each player in each row.
The view is driven by our controller, responsible for visually displaying information for the user.

`Sanguine.Main` combines the textual view, controller, and model together to run a full game in the console.
It loads the decks from the file paths that the user inputs using `DeckManager`,
and uses the `SanguineConsoleController` to run and play the game in the console.
The Main function is initializing and running the controller, but is not directly interacting with it
after the game has started.


## Key subcomponents

`BasicSanguineBoard` manages the current state of the board, and tracks the effects on the board that
pawns, placing cards, and colors have. This subcomponent focuses on ensuring that the board is
properly set up and is being correctly influenced by player card placement.

`BasicSanguineCard` represents a simple game card that contains the card name, pawn count,
value, and player. This component also allows testing equality to another card.

`Player` is an enum Class that represents the two types of players in the game.
This component has a method to return the player's appropriate opponent.

`DeckManager` is a class that only has one static method to read valid player decks from a given file path.


## Source organization

The controller subpackage of sanguine provides the following components:
- `SanguineConsoleController`

The model subpackage provides the following components:
- `BasicSanguineBoard`
- `BasicSanguineCard`
- `BasicSanguineModel`
- `Player`

The view subpackage provides the following components:
- `SanguineView`

The parent sanguine package contains all of the above and the following additional components:
- `DeckManager`
- `Sanguine`


## Changes for Part 2:


One of the changes from last assignment was modifying the interface by taking all the methods that did
not mutate the game:

`SanguineModel` handles the mutable methods that change the game including startGame, placeCard, drawCard, and pass turn
The `ReadOnlySanguineModel` handles the methods that do not mutate it such as isGameOver, getRows, and getCurrentPlayer

With this, `SanguineModel` is now going to extend the `ReadOnlySanguineModel` so that is contains all
the observer methods too

The main purpose for this change was so that the view cannot directly modify the model.

Furthermore, another key change we fixed in existing files were in the `BasicSanguineBoard`
and main `BasicSanguineModel` class. Before, the model could not access the methods of
getPawns, getCard, and getPawnColor from the board class. However, we later realized these
observer methods were crucial for creating a mock and testing the strategies methods.

As a result, we added the methods in the  `SanguineModel`interface and with the board field accessed
the methods in the `BasicSanguineModel` class.


The new classes and interfaces we included are:

### Controller
`BasicSanguineController`- Unlike the console controller, this controller incorporates th GUI view and
CardListener to handle user inputs and clicks within the JFrame. This includes the entire gaming process along with
handling the clicks on a card and on a board as well as passing

`GamePlayer`- This new interface allows for the player to incorporate the two strategies FillFirst and MaximizeRowScore
and pick which strategy from there

`SanguinePlayer` implements the GamePlayer interface, in where th player can pick one of strategies that were implemented


### Model
`ReadOnlySanguineModelAdapter`- This class makes it so that any type of SanguineModel passed within
it only has access to readonly features, thereby making it so the view is unable to mutate anything

### New Package: Strategies:

For all of our strategies, the search pattern for the red player is left to right, top to bottom, and for the
blue player it is right to left, top to bottom.

`SanguineStrategy` is an interface which has a common method to do one thing: which is move the card. The method
chooseMove decides a valid move based on the condition of the strategy the user wants to pick
(which are in their own classes)

`SanguineMove` is a helper class which represents a move when the player places the card on the board

`FillFirst` the player chooses the first card and location the user can place within the board

`MaximizeRowScore` the player aims to maximize their score(not just increase) so that they are winning, visiting
each row from top to bottom

`ControlBoard` the player aims to maximize the amount of board spaces they control

#### Testing

These strategies are all tested thoroughly to ensure that they choose the correct move.
To assist in testing, there is a new mock model called `TrackingSanguineModel` which tracks
what cells on the board were traversed by the strategy.

### View:

`BasicBoardPanel` allows for the board for Sanguine in the top half of the JFrame to be set up according to the rows and cols
specification

`BasicHandPanel` allows for the hand the bottom half od the JFrame to be set up, based on the number of cards and hand size
for Sanguine

`CardListener` is an interface that serves as an event listener for selecting cards, placing cards,
confirming placement, and passing a turn.

`GUISanguineView` is an interface that presents a graphical view of the Sanguine game and vidually shows
how a card or board is being selected

`SanguineBoardPanel` is an interface that handles subscribing to the listener and marking the cell that is selected on the board

`SanguineHandPanel` is an interface that handles subscribing to the listener to receive proper messages from the user based
on the cards they select from the hand panel. It also handles marking the card as an index in the hand panel

Key Board press- C to confirm, P to pass; When cards and cells are clicked they are highlighted.

`SanguineViewFrame` is the main frame(or window) for the entire game of Sanguine, combining the board and hand panels
knowing when to switch from one type of frame to the next(if a player passes or confirms their move-
pass is p and confirm is c). It therefore goes to the next player(and also draws the card)

### The new main class

`SanguineGUI`- Runs the game in a proper Window frame based on the proper file path args[], thereby allowing to user to
have a proper experience. This is where we use the adapter to make sure the view in main cannot modify the model


# JAR instructions

See the new updated Jar instructions for part 3 below:


## Changes for Part 3

New classes/interfaces we added are:

`AiPlayer`- This class implements the interface(GamePlayer) and uses strategies to make a move, 
having the listener handle all the actions. The constructor takes in the player, strategy the AI is using 
and the model 
`HumanPlayer`- This class implements the same interface but it does not use any strategies. 
It simply takes in the Player(RED or BLUE) and the model.

`ModelMoveListener`-This interface makes it so that a listener can record any of the players actions and 
notify the other player accordingly that it is their turn to make a move


However, one class we removed was:

`SanguinePlayer`- This is because it was not needed due to the assignment requiring for us to have two player classes
(Machine and human), we felt it was unecessary to still leave it in. 

To existing classes, one of the key changes were:

`BasicSanguineController`- To start off, we almost completely removed the aspects of our former playGame method 
in the controller, and condensed it down to view.makeVisible just to make the JFrames pop up. We also added three more fields- 
gameplayer, playerturn and currentlyplaying. With this, we created three more methods-  
playerTurn, playMove, and handleGameOver(made a seprate method to handle the game being over to properly display the messages)

These methods would display the proper titles on each JFrame and ensure each user could smoothly click on each cell/card 
when it was their turn. 

Furthermore, we even made it so that if the user causes an invalid click, an error message would pop up to tell the player

`BasicSanguineModel`- Added a few methods to the model, as we now had the ModelMoveListener 
to track the methods the model would execute and would have to alert one player of what happens. 
We created a new List of ModelMoveListeners and then had a subcribe method where the controller can link the model 
and itself based on the listener. With this, the controller is able to subscribe to the model. We even added a private method(alertPlayer) to alert that it is their turn to make a move
(based on the two subscribers/players of the list).

`SanguineViewFrame`-The view frame, we added another argument to the constructor, which was the player. This is so that in the main,
it knows to have red cards on one frame and blue cards on another.

`SanguineGui`- In the main class, we had a seprate helper method that handles each case- human vs human, strat1 vs. human, etc. 

Based on the sample arguments on canvas, we decided to ensure args[] had a at least 6 string arguments going in the order 
of rows, columns, the redDeckPath, the BlueDeckPath, and the playertypes

When run, the main class allows for any type of possiblity through the two frames-playing against a computer or a human(regardless of which color)

# Jar Instructions:

Our project jar file is named `f25-hw07-group-Camvik-dev.jar`, and is located in the parent directory.
Running the jar requires six arguments:
- rows
- columns
- redDeckPath
- blueDeckPath
- 1st playerType (human, fillFirst, maximizeRowScore, controlBoard)
- 2nd playerType (human, fillFirst, maximizeRowScore, controlBoard)

To run an example configuration of our program, execute
`java -jar f25-hw07-group-Camvik-dev.jar 5 7 docs/5x7.deck docs/5x7.deck human controlBoard` in the parent directory,
so it can access docs/5x7.deck.
