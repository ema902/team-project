package use_case.flashcard_studying;

/**
 * The OutputBoundary for the FlashcardStudying use case
 */
public interface FlashcardStudyingOutputBoundary {
    /**
     * Prepares the success view for the FlashcardStudying Use Case.
     * @param outputData the output data
     */
    void prepareSuccessView(FlashcardStudyingOutputData outputData);

    /**
     * Prepares the fail view for the FlashcardStudying Use Case.
     * @param message the error message
     */
    void prepareFailView(String message);
}
