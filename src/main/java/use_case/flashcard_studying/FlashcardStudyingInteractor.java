package use_case.flashcard_studying;
import data_access.FlashcardDataAccessInterface;
import entities.Deck;
import entities.Card;
import entities.DeckInterface;
import entities.ProxyDeck;

/**
 * The FlashcardStudyingInteractor
 */
public class FlashcardStudyingInteractor implements FlashcardStudyingInputBoundary {

    private final FlashcardStudyingOutputBoundary presenter;
    private final FlashcardDataAccessInterface dao;
    private DeckInterface currentDeck;

    public FlashcardStudyingInteractor(FlashcardStudyingOutputBoundary presenter, FlashcardDataAccessInterface dao) {
        this.presenter = presenter;
        this.dao = dao;
    }
    /**
     * Returns the currentDeck for testing purposes.
     */
    public DeckInterface getCurrentDeck() {
        return currentDeck;
    }

    /**
     * Executes the Flashcard Studying Use Case.
     */
    public void execute(FlashcardStudyingInputData inputData) {
        if (inputData.getButtonClicked().equals("Start")) {
            // check if user didn't input a new deck
            if (inputData.getDeckTitle() == null) {
                presenter.prepareFailView("You need to input a title and press Start");
                return;
            } else {
                // check if that deck is in dao
                try {
                    Deck deck = dao.loadDeck(inputData.getDeckTitle());
                    currentDeck = new ProxyDeck(deck);
                } catch (IllegalStateException e) {
                    // otherwise, the title is invalid
                    presenter.prepareFailView("Invalid deck title");
                    return;
                }
            }
            // user pressed a button besides start, but the currentDeck is null
        } else if (currentDeck == null) {
            presenter.prepareFailView("You need to input a title and press Start");
            return;
            // current deck is not null
        } else if (inputData.getButtonClicked().equals("Flip")) {
            Card currentCard = currentDeck.getCurrentCard();
            currentCard.flip();
            presenter.prepareSuccessView(new FlashcardStudyingOutputData(currentCard.getText()));
            return;
        } else if (inputData.getButtonClicked().equals("Knew it")) {
            currentDeck.removeCurrentCard();
        }
        // so, button is "Start", "Still learning" or "Knew it"
        // try to get a new card
        Card currentCard = currentDeck.getCard();
        // if it's null, prepare fail view
        if (currentCard == null) {
            currentDeck = null;
            presenter.prepareFailView("All done!");
        } else {
            // make sure the new card displays the question facing up
            currentCard.setQuestionFacingUp();
            presenter.prepareSuccessView(new FlashcardStudyingOutputData(currentCard.getText()));
        }

    }


}
