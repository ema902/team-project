package use_case.use_case_EvaluateGuess;

import entities.Game.CandleGame;
import entities.Game.CandleGameSession;
import entities.Game.Guess;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * The interactor for the Evaluate Guess use case.
 */
public class EvaluateGuessInteractor implements EvaluateGuessInputBoundary {
  private final EvaluateGuessOutputBoundary presenter;
  private final CandleGameSession candleGameSession;

  /**
   * Constructor for the Evaluate Guess use case.
   */
  public EvaluateGuessInteractor(
      EvaluateGuessOutputBoundary presenter,
      CandleGameSession candleGameSession) {
    this.presenter = presenter;
    this.candleGameSession = candleGameSession;
  }

  /**
   * Executes the use case.
   *
   * @param inputData represents the user's submitted guess.
   */
  @Override
  public void execute(EvaluateGuessInputData inputData) {
    // No guess was submitted
    if (inputData == null) {
      presenter.prepareFailView("You have to enter a guess.");
      return;
    }

    CandleGame game = candleGameSession.getGame();
    String guess = inputData.getGuess();
    String secretCode = game.getSecretCode();
    Guess newGuess = new Guess(guess, secretCode);
    game.addGuess(newGuess);
    List<String> feedback = newGuess.getFeedback().stream()
        .map(Enum::name)
        .collect(Collectors.toList());

    int attemptsRemaining = game.getAttemptsRemaining();
    String gameCondition = game.getGameCondition().name();
    List<List<String>> pastGuesses = new ArrayList<>();
    List<List<String>> pastFeedback = new ArrayList<>();
    for (Guess pastGuess : game.getGuesses()) {
      List<String> digits = new ArrayList<>();
      for (int i = 0; i < pastGuess.getGuessedCode().length(); i++) {
        digits.add(String.valueOf(pastGuess.getGuessedCode().charAt(i)));
      }
      List<String> candleTypes =
          pastGuess.getFeedback().stream().map(Enum::name).collect(Collectors.toList());
      pastGuesses.add(digits);
      pastFeedback.add(candleTypes);
    }

    EvaluateGuessOutputData outputData =
        new EvaluateGuessOutputData(
            feedback, attemptsRemaining, gameCondition, pastGuesses, pastFeedback);
    presenter.prepareSuccessView(outputData);

  }
}
