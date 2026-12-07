package data_access;

import entities.Deck;

/**
 * DataAccessInterface for flashcard generator and studying use case.
 */
public interface FlashcardDataAccessInterface {
  /**
   * Saves a flashcard deck.
   *
   * @param deck the Deck entity to be saved
   */
  void saveDeck(Deck deck);

  /**
   * Loads a flashcard deck based on its identifier.
   *
   * @param deckId the identifier of the deck to be loaded
   * @return the loaded Deck entity
   */
  Deck loadDeck(String deckId);
}
