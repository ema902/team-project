package interface_adapters.candle_game;

import use_case.use_case_EvaluateGuess.EvaluateGuessInputBoundary;
import use_case.use_case_EvaluateGuess.EvaluateGuessInputData;

/**
 * Controller for the Evaluate Guess use case.
 */
public class EvaluateGuessController {
  private final EvaluateGuessInputBoundary inputBoundary;

  /**
   * Constructor for controller for the Evaluate Guess use case.
   */
  public EvaluateGuessController(
      final EvaluateGuessInputBoundary inputBoundary) {
    this.inputBoundary = inputBoundary;
  }

  /**
   * The method to execute the use case.
   *
   * @param guess represents the user's guess input
   */
  public void execute(String guess) {
    EvaluateGuessInputData inputData = new EvaluateGuessInputData(guess);
    inputBoundary.execute(inputData);
  }
}
