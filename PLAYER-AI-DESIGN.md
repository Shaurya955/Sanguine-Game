##  Players - Human or machine?

How do you envision instantiating user-players and your model, so that you could play a few moves of the game?

To instantiate user-players interacting with our model, 
we allow open usage of the `placeCard` and `passTurn` methods of `BasicSanguineModel`.
This allows a controller implementation to call it on the model using user console inputs,
like how it does in our `SanguineConsoleController` implementation, but also in potential future implementations
that may involve one human player and one AI player interacting with the same model.
So long as the controller enforces proper turn order between the user and the AI, they will be able to
interact in our implementation.

A new controller to delegate moves between an AI and a human player would involve alternating between taking
user input from the console or a GUI, and taking move input from an AI-powered user-model.