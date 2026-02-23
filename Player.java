package sanguine.model;

/**
 * Stores the red and blue player types and also gets who
 * their opponent is.
 * This enum class ensures that there are two players in the game and
 * has a method to ensure the appropriate opponent
 * An enum would be appropriate here as it would be easy to call in
 * other classes where the object Player is needed, and specific type would
 * just call Player.RED or PLAYER.BLUE.
 */
public enum Player {
  RED("R"),
  BLUE("B");

  private final String type;

  /**
   * This method sets the Player Value in the enum class.
   */
  Player(String type) {
    this.type = type;
  }

  /**
   * Gets the string representation of the player.
   *
   * @return player as string
   */
  public String getType() {
    return type;
  }

  /**
   * Gets the opponent player based on the case of the enum.
   *
   * @return the appropriate opponent player object
   */
  public Player playerOpponent() {
    return switch (this) {
      case RED -> BLUE;
      case BLUE -> RED;
    };
  }
}