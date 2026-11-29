package entities;

/**
 * An interface representing a flashcard deck. Notably, its required method returns a card from the deck.
 */
public interface DeckInterface {

    Card getCard();

    Card getCurrentCard();

    void removeCurrentCard();

}
