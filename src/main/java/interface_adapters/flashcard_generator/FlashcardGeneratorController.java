package interface_adapters.flashcard_generator;

import java.util.List;
import use_case.flashcard_generator.FlashcardGeneratorInputBoundary;
import use_case.flashcard_generator.FlashcardGeneratorInputData;
import use_case.flashcard_generator.FlashcardGeneratorInputData.TextPiece;

/**
 * Controller for FlashcardGenerator. Passes InputData to the Interactor through InputBoundary.
 */
public class FlashcardGeneratorController {
  private final FlashcardGeneratorInputBoundary interactor;

  /**
   * Constructs the FlashcardGenerator Controller.
   *
   * @param interactor the InputBoundary for the flashcard generator use case
   */
  public FlashcardGeneratorController(FlashcardGeneratorInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Creates InputData object and passes it to Interactor.
   *
   * @param textPieceList the list of text pieces provided by the View
   */
  public void execute(List<TextPiece> textPieceList) {
    FlashcardGeneratorInputData data = new FlashcardGeneratorInputData(textPieceList);
    interactor.execute(data);

  }
}
