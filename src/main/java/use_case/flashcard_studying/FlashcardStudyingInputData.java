package use_case.flashcard_studying;

/**
 * The InputData for the FlashcardStudying use case.
 */
public class FlashcardStudyingInputData {

  private String buttonClicked;
  private String deckTitle;

  /**
   * Constructs InputData for the FlashcardStudying use case.
   *
   * @param buttonClicked the button that was clicked
   * @param deckTitle the deckTitle that was inputted
   */
  public FlashcardStudyingInputData(String buttonClicked, String deckTitle) {
    this.buttonClicked = buttonClicked;
    this.deckTitle = deckTitle;
  }

  /**
   * Constructs InputData for the FlashcardStudying use case.
   *
   * @param buttonClicked the button that was clicked
   */
  public FlashcardStudyingInputData(String buttonClicked) {
    this.buttonClicked = buttonClicked;
  }

  /**
   * Returns the button that was clicked: Start, Knew it, Still Learning.
   */
  public String getButtonClicked() {
    return buttonClicked;
  }

  /**
   * Returns the title of the deck that was inputted.
   */
  public String getDeckTitle() {
    return deckTitle;
  }
}
