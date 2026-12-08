package interface_adapters.candle_game;

import java.util.ArrayList;
import java.util.List;

/**
 * The ViewModel for the Candle Game View.
 */

public class CandleGameViewModel {

  private List<String> candleFeedback;
  private int attemptsRemaining;
  private String gameCondition;
  private List<List<String>> pastGuesses;
  private List<List<String>> pastFeedback;
  private final List<CandleGameViewModelListener> listeners = new ArrayList<>();

  /**
   * Returns the feedback for the candle flames.
   */
  public List<String> getCandleFeedback() {
    return candleFeedback;
  }

  /**
   * Sets the feedback for the candle flames.
   */
  public void setCandleFeedback(List<String> candleFeedback) {
    this.candleFeedback = candleFeedback;
  }

  /**
   * Returns the nested list for the past guesses.
   */
  public List<List<String>> getPastGuesses() {
    return pastGuesses;
  }

  /**
   * Sets the nested list of the past guesses.
   */
  public void setPastGuesses(List<List<String>> pastGuesses) {
    this.pastGuesses = pastGuesses;
  }

  /**
   * Returns the nested feedback for the past guesses.
   */
  public List<List<String>> getPastFeedback() {
    return pastFeedback;
  }

  /**
   * Sets the nested feedback for the past guesses.
   */
  public void setPastFeedback(List<List<String>> pastFeedback) {
    this.pastFeedback = pastFeedback;
  }

  /**
   * Returns the user's remaining attempts.
   */
  public int getAttemptsRemaining() {
    return attemptsRemaining;
  }

  /**
   * Sets the remaining attempts.
   */
  public void setAttemptsRemaining(int attemptsRemaining) {
    this.attemptsRemaining = attemptsRemaining;
  }

  /**
   * Returns the game's condition.
   *
   * @return the game condition
   */
  public String getGameCondition() {
    return gameCondition;
  }

  /**
   * Sets the game's condition.
   *
   */

  public void setGameCondition(String gameCondition) {
    this.gameCondition = gameCondition;
  }

  /**
   * Set message to current message.
   *
   * @param message the message to set error
   */
  public void setMessage(String message) {
    // This method is empty because it represents the fail view.
  }

  /**
   * Registers a listener to be notified when the Evaluate Guess View Model changes.
   *
   * @param listener to be notified when the view model changes.
   */
  public void addListener(CandleGameViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies when the games state has changed.
   */
  public void notifyStateChanged() {
    for (CandleGameViewModelListener listener : listeners) {
      listener.candleGameStateChanged();
    }
  }

}
