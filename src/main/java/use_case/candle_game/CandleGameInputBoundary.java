package use_case.candle_game;

/**
 * Defines the input operations for the Inspirational Quote use case.
 */
public interface CandleGameInputBoundary {

  /**
   * Initializes the game.
   */
  void initGame(); // initialize the game

  /**
   * Quits the game.
   */
  void quitGame(); // quits the game when user clicks to the quit button

  /**
   * Shows the instructions.
   */
  void showInstructions(); // show instructions when user clicks to the instructions button

  /**
   * Handles the expiration of timer and ends the current game.
   */
  void timerExpired(); // input comes from the timer and ends the game, directing user to focus page
}


