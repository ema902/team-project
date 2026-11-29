package entities;

import java.util.ArrayList;
import java.util.Random;

/**
 * A proxy for Deck. Implements the DeckInterface and stores a Deck as an attribute. The proxy allows
 * FlashcardStudyingInteractor to remove cards, without altering the true Deck.
 */

public class ProxyDeck implements DeckInterface {
    private ArrayList<Card> flashcardDeck;
    private Deck deck;
    private Card currentCard;
    public ProxyDeck(Deck deck) {
        this.deck = deck;
        // copy the cards from the true deck object
        flashcardDeck = new ArrayList<>(deck.getFlashcardDeck());
    }

    /**
     * Returns a card from the deck. This card is random, and should not match the previous card
     * that was returned.
     */
    public Card getCard() {
        // if we've finished the deck, stop
        if (flashcardDeck.isEmpty()) {
            currentCard = null;
            return null;
        }
        // if the deck has length 1, return the only card in it
        if (flashcardDeck.size() == 1) {
            currentCard = flashcardDeck.get(0);
            return currentCard;
        }
        // repeatedly search for a card that isn't the same as the current one
        // the deck shouldn't be null here, but currentCard might be
        Random r = new Random();
        int num = r.nextInt(flashcardDeck.size());
        while (flashcardDeck.get(num) == currentCard) {
            num = r.nextInt(flashcardDeck.size());
        }
        currentCard = flashcardDeck.get(num);
        return flashcardDeck.get(num);
    }
    public void addCard(Card card){
        flashcardDeck.add(card);
    }
    /**
     * Removes the currentCard from the flashcardDeck
     */
    public void removeCurrentCard() {
        if (flashcardDeck != null) {
            flashcardDeck.remove(currentCard);
        }
    }

    public Card getCurrentCard() {
        return currentCard;
    }

    public Deck getTrueDeck() {
        return deck;
    }

    public ArrayList<Card> getFlashcardDeck() {
        return flashcardDeck;
    }
}
