package use_case.candle_game;

/**
 * Defines the output operation for the Candle Game Use Case.
 */
public interface CandleGameOutputBoundary {

  /**
   * Prepare the Candle Game View after a new game is initialized.
   *
   * @param outputData the output data that will be displayed on view.
   */
  void prepareGameView(CandleGameOutputData outputData);
  // after initializing finished, goes to candle game view and displays the screen

  /**
   * Prepares the break view when someone quits the game.
   */
  void prepareBreakView();
  // gets activated when quitGame() is called, return to Break view

  /**
   * Prepares the focus view when the timer is expired.
   */
  void prepareFocusView(); // when timer is expired, return to focus view

  /**
   * Prepares the instructions when requested.
   */
  void prepareInstructionsView(); // get triggered through instructions button

}
