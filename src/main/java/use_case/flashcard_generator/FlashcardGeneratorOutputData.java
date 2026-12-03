package use_case.flashcard_generator;

/**
 * OutputData for flashcard generator use case.
 */
public class FlashcardGeneratorOutputData {
  private final String title;

  /**
   * Constructs the output data for the flashcard generator use case.
   *
   * @param title the title of the generated Deck
   */
  public FlashcardGeneratorOutputData(String title) {
    this.title = title;
  }

  /**
   * Retrieved title of Deck.
   *
   * @return title of Deck Entity
   *
   */
  public String getTitle() {
    return this.title;
  }
}
