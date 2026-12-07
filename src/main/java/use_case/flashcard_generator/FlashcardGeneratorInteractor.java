package use_case.flashcard_generator;

import data_access.FlashcardDataAccessInterface;
import entities.Card;
import entities.Deck;
import java.util.ArrayList;
import java.util.List;
import use_case.flashcard_generator.FlashcardGeneratorInputData.TextPiece;

/**
 * Implements the flashcard generation use case by converting text
 * into Flashcard entities in a Flashcard Deck entity
 * and then saves it into a new JSON file through the DataAccessInterface.
 */
public class FlashcardGeneratorInteractor implements FlashcardGeneratorInputBoundary {

  private final FlashcardDataAccessInterface dao;
  private final FlashcardGeneratorOutputBoundary presenter;

  /**
   * Constructs the flashcard generator interactor.
   *
   * @param dao       the flashcard data access interface
   * @param presenter the flashcard generator presenter
   */
  public FlashcardGeneratorInteractor(FlashcardDataAccessInterface dao,
                                      FlashcardGeneratorOutputBoundary presenter) {
    this.dao = dao;
    this.presenter = presenter;
  }

  /**
   * Creates entities from user input and saves the deck.
   * Prepares the appropriate success or failure view.
   *
   * @param data the InputData object
   */
  @Override
  public void execute(FlashcardGeneratorInputData data) {

    for (TextPiece piece : data.getListTextPiece()) {
      if (piece == null || piece.getText() == null) {
        presenter.prepareFailView("Incorrect format (empty space)");
        return;
      }
    }

    List<TextPiece> formattedTextPieces = combineTextPieces(data);
    if (formattedTextPieces.isEmpty()) { // No text is entered
      presenter.prepareFailView("You have to enter at least one question and answer");
      return;

    }

    if (formattedTextPieces.size() % 2 == 1) {
      presenter.prepareFailView("Incorrect format, please see tutorial");
      return;
    }

    Deck deck = new Deck("Temp title", new ArrayList<>());
    for (int i = 0; i < formattedTextPieces.size() / 2; i++) { // Creates the deck

      TextPiece title = formattedTextPieces.get(2 * i);
      TextPiece answer = formattedTextPieces.get(2 * i + 1);

      if (!(title.isBold())) { // makes sure it's a bold/unbold pair
        presenter.prepareFailView("Incorrect format, please see tutorial");
        return;
      }
      Card flashcard = new Card(title.getText(), answer.getText());
      deck.addCard(flashcard);

    }
    dao.saveDeck(deck);
    FlashcardGeneratorOutputData output = new FlashcardGeneratorOutputData(deck.getTitle());
    presenter.prepareSuccessView(output);
  }

  /**
   * Combines all the questions and answers into condensed TextPieces.
   *
   * @param data the InputData object
   * @return the list of formatted TextPieces
   */
  private List<TextPiece> combineTextPieces(FlashcardGeneratorInputData data) {
    List<TextPiece> textPieces = data.getListTextPiece();
    List<TextPiece> formattedTextPieces = new ArrayList<>();
    Boolean currentBold = null;
    TextPiece pieceToAdd = null;
    for (TextPiece piece : textPieces) {
      if (piece.getText().isBlank()) {
        if (pieceToAdd != null) {
          pieceToAdd.setText(pieceToAdd.getText() + piece.getText());
        }
        continue; // ends current iteration if white space occurs
      }
      if (currentBold == null) {
        currentBold = piece.isBold();
        pieceToAdd = new TextPiece(piece.getText(), piece.isBold());
      } else if (currentBold == piece.isBold()) {
        pieceToAdd.setText(pieceToAdd.getText() + " " + piece.getText());
      } else {
        currentBold = piece.isBold();
        formattedTextPieces.add(pieceToAdd);
        pieceToAdd = new TextPiece(piece.getText(), piece.isBold());
      }


    }
    if (pieceToAdd != null) {
      formattedTextPieces.add(pieceToAdd);
    }
    return formattedTextPieces;
  }
}
