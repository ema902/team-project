package entities;

import java.util.ArrayList;
import java.util.Random;

/**
 * An entity representing a Deck containing Cards.
 */
public class Deck implements DeckInterface {
  private ArrayList<Card> flashcardDeck;
  String title;

  /**
   * The constructor for the Deck entity.
   */
  public Deck(String title, ArrayList<Card> flashcardDeck) {
    this.title = title;
    this.flashcardDeck = flashcardDeck;
  }

  /**
   * Returns a card from the deck.
   */
  public Card getCard() {
    if (flashcardDeck.isEmpty()) {
      return null;
    } else {
      return flashcardDeck.get(0);
    }
  }

  public Card getCurrentCard() {
    return null;
  }
  /**
   * Add a given card to the Deck.
   */

  public void addCard(Card card) {
    flashcardDeck.add(card);

  }
  /**
   * Remove the first card in the deck.
   */

  public void removeCurrentCard() {
    if (!flashcardDeck.isEmpty()) {
      flashcardDeck.remove(0);
    }
  }

  public String getTitle() {
    return this.title;
  }

  public ArrayList<Card> getFlashcardDeck() {
    return this.flashcardDeck;
  }

  public void setTitle(String title) {
    this.title = title;
  }

}
