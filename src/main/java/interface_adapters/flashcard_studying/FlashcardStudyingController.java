package interface_adapters.flashcard_studying;

import use_case.flashcard_studying.FlashcardStudyingInteractor;
import use_case.flashcard_studying.FlashcardStudyingInputBoundary;
import use_case.flashcard_studying.FlashcardStudyingInputData;

/**
 * Controller for the FlashcardStudying Use case.
 */
public class FlashcardStudyingController {
  private final FlashcardStudyingInputBoundary interactor;
  /**
   * Controller for the FlashcardStudying use case.
   */

  public FlashcardStudyingController(FlashcardStudyingInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Executes the FlashcardStudying Use Case.
   *
   * @param button the button that was pressed (Start, Knew it, Still learning)
   */
  public void execute(String button) {
    FlashcardStudyingInputData inputData = new FlashcardStudyingInputData(button);
    interactor.execute(inputData);
  }

  /**
   * Executes the FlashcardStudying Use Case.
   *
   * @param button the button that was pressed (Start, Knew it, Still learning)
   * @param title  the deck title the user inputted (optional)
   */
  public void execute(String button, String title) {
    FlashcardStudyingInputData inputData = new FlashcardStudyingInputData(button, title);
    interactor.execute(inputData);

  }
}
