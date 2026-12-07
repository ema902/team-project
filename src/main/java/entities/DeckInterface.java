package entities;

/**
 * An interface representing a flashcard deck.
 * Notably, its required method returns a card from the deck.
 */
public interface DeckInterface {
  /**
   * Returns a card from the deck.
   */
  Card getCard();
  /**
   * Returns the current card.
   */

  Card getCurrentCard();
  /**
   * Removes the current card from the deck.
   */

  void removeCurrentCard();

}
