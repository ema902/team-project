package entities.Game;

/**
 * Entity for Candle Game Session.
 */
public class CandleGameSession {
  private CandleGame game;

  /**
   * Sets the game.
   */
  public void setGame(CandleGame game) {
    this.game = game;
  }

  /**
   * Returns the game.
   *
   * @return the game.
   */
  public CandleGame getGame() {
    return game;
  }
}
