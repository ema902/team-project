package use_case.flashcard_studying;

/**
 * The OutputData for the FlashcardStudying use case
 */
public class FlashcardStudyingOutputData {

    private String text;

    public FlashcardStudyingOutputData(String text) {
        this.text = text;
    }

    /**
     * Returns the text (question/answer) from a flashcard
     */
    public String getText() {
        return text;
    }
}
