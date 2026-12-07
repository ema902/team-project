package use_case.evaluate_guess;

/**
 * The input boundary for the Evaluate Guess Use Case.
 */
public interface EvaluateGuessInputBoundary {
  /**
   * The method of executing the use case.
   *
   * @param inputData is the user's input.
   */
  public void execute(EvaluateGuessInputData inputData);
}
