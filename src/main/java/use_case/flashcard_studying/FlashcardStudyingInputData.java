package use_case.flashcard_studying;
/**
 * The InputData for the FlashcardStudying use case.
 */
public class FlashcardStudyingInputData {

    private String buttonClicked;
    private String deckTitle;

    public FlashcardStudyingInputData(String buttonClicked, String deckTitle) {
        this.buttonClicked = buttonClicked;
        this.deckTitle = deckTitle;
    }

    public FlashcardStudyingInputData(String buttonClicked) {
        this.buttonClicked = buttonClicked;
    }
    /**
     * Return the button that was clicked: Start, Knew it, Still Learning
     */
    public String getButtonClicked() {
        return buttonClicked;
    }

    /**
     * Return the title of the deck that was inputted.
     */
    public String getDeckTitle() {
        return deckTitle;
    }
}
