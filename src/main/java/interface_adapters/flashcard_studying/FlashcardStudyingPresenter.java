package interface_adapters.flashcard_studying;

import use_case.flashcard_studying.FlashcardStudyingOutputBoundary;
import use_case.flashcard_studying.FlashcardStudyingOutputData;

/**
 * Presenter for the FlashcardStudying Use Case.
 */
public class FlashcardStudyingPresenter implements FlashcardStudyingOutputBoundary {

  private final FlashcardStudyingViewModel viewModel;
  /**
   * Constructs the FlashcardStudying Presenter.
   *
   * @param viewModel the viewModel for this Presenter.
   */

  public FlashcardStudyingPresenter(FlashcardStudyingViewModel viewModel) {
    this.viewModel = viewModel;
  }

  /**
   * Prepares the FlashcardStudyingViewModel for a successful execution of the use case.
   */
  public void prepareSuccessView(FlashcardStudyingOutputData outputData) {
    final FlashcardStudyingState studyingState = viewModel.getState();
    studyingState.setText(outputData.getText());
    studyingState.setError("");
    studyingState.setTitle("Time to review!");
    viewModel.notifyStateChanged();
  }

  /**
   * Prepares FlashcardStudyingViewModel for failure. An error message will be displayed; deck title
   * and flashcard text will be empty.
   */
  public void prepareFailView(String message) {
    final FlashcardStudyingState studyingState = viewModel.getState();
    studyingState.setError(message);
    studyingState.setText("");
    studyingState.setTitle("");
    viewModel.notifyStateChanged();
  }

}
