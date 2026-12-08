package use_case.candle_game;

import entities.Game.GameCondition;

/**
 * The output data required to display the current state of the candle game.
 */
public class CandleGameOutputData {
  private final int maxTries;
  private final int attemptedTries;
  private final GameCondition gameCondition;

  /**
   * Contructs the output data for the candle game.
   *
   * @param maxTries max tries user can make.
   * @param attemptedTries how many attempts made so that we can show it to the player.
   * @param gameCondition If the game was Won, Lost, still going
   */
  public CandleGameOutputData(int maxTries, GameCondition gameCondition, int attemptedTries) {
    this.maxTries = maxTries;
    this.attemptedTries = attemptedTries;
    this.gameCondition = GameCondition.ON_GOING;
  }

  /**
   * Gets the maximum number of allowed guesses.
   *
   * @return maximum number of guesses
   */
  public int getMaxTries() {
    return maxTries;
  }

  /**
   * Gets the number of guesses user already made.
   *
   * @return number of guesses user already made
   */
  public int getAttemptedTries() {
    return attemptedTries;
  }

  /**
   * Gets current condition of the game.
   *
   * @return current condition of the game
   */
  public GameCondition getGameCondition() {
    return gameCondition;
  }
}
