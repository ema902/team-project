package use_case.use_case_EvaluateGuess;

/**
 * The input data for the Evaluate Guess Use Case.
 */
public class EvaluateGuessInputData {
  private String guess;

  /**
   * Constructor for input data for the Evaluate Guess Use Case.
   *
   * @param guess represents the user's guess.
   */
  public EvaluateGuessInputData(String guess) {
    this.guess = guess;
  }

  /**
   * Returns the guessed code.
   *
   * @return the guessed code .
   */
  public String getGuess() {
    return guess;
  }

}
