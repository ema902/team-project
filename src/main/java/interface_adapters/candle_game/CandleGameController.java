package interface_adapters.candle_game;

import use_case.candle_game.CandleGameInputBoundary;

/**
 * Controller for the Candle Game use case.
 */
public class CandleGameController {
  private final CandleGameInputBoundary candleGameInputBoundary;

  /**
   * Constructor for controller for the Candle Game use case.
   *
   * @param candleGameInputBoundary for the use case
   */
  public CandleGameController(CandleGameInputBoundary candleGameInputBoundary) {
    this.candleGameInputBoundary = candleGameInputBoundary;
  }

  /**
   * Initializes a new Candle Game session.
   */
  public void initGame() {
    candleGameInputBoundary.initGame();
  }

  ;

  /**
   * Quits, and resets, the current game session.
   */
  public void quitGame() {
    candleGameInputBoundary.quitGame();
  }

  ;

  /**
   * Shows Instructions on how to play Candle Game.
   */
  public void showInstructions() {
    candleGameInputBoundary.showInstructions();
  }

  ;
  /**
   * Handles the expiration of the timer.
   */
  public void timerExpired() {
    candleGameInputBoundary.timerExpired();
    System.out.println("controller: timerExpired");

  }

}

