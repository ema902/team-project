package use_case.use_case_EvaluateGuess;

/**
 * The input boundary for the Evaluate Guess Use Case.
 */
public interface EvaluateGuessInputBoundary {
  /**
   * The method of executing the use case.
   *
   * @param inputData is the user's input.
   */
  void execute(EvaluateGuessInputData inputData);
}
