package use_case.evaluate_guess;

/**
 * The output boundary for the Evaluate Guess Use Case.
 */
public interface EvaluateGuessOutputBoundary {
  /**
   * Prepares the success view for the Evaluate Guess Use Case.
   *
   * @param outputData the output data
   */
  public void prepareSuccessView(EvaluateGuessOutputData outputData);

  /**
   * Prepares the fail view for the Evaluate Guess Use Case.
   *
   * @param errorMessage the explanation of the failure
   */
  public void prepareFailView(String errorMessage);

}
