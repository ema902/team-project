package use_case.flashcard_generator;

/**
 * OutputBoundary for flashcard generator use case.
 */
public interface FlashcardGeneratorOutputBoundary {

  /**
   * Prepares the fail view if flashcard generation is unsuccessful.
   *
   * @param errorMessage the error message to be displayed
   */
  void prepareFailView(String errorMessage);

  /**
   * Prepares the success view if flashcard generation is successful.
   *
   * @param output the output data containing the generated deck title
   */
  void prepareSuccessView(FlashcardGeneratorOutputData output);
}

