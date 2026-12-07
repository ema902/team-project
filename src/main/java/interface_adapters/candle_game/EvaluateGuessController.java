package interface_adapters.candle_game;

import use_case.evaluate_guess.EvaluateGuessInputBoundary;
import use_case.evaluate_guess.EvaluateGuessInputData;

/**
 * Controller for the Evaluate Guess use case.
 */
public class EvaluateGuessController {
  private final EvaluateGuessInputBoundary evaluateGuessInteractor;

  /**
   * Constructor for controller for the Evaluate Guess use case.
   */
  public EvaluateGuessController(
      final EvaluateGuessInputBoundary evaluateGuessInteractor) {
    this.evaluateGuessInteractor = evaluateGuessInteractor;
  }

  /**
   * The method to execute the use case.
   *
   * @param guess represents the user's guess input
   */
  public void execute(String guess) {
    EvaluateGuessInputData inputData = new EvaluateGuessInputData(guess);
    evaluateGuessInteractor.execute(inputData);
  }
}
