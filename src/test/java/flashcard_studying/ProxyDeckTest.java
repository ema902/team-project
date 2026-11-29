package flashcard_studying;

import entities.Deck;
import entities.Card;


import entities.ProxyDeck;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class ProxyDeckTest {

    private final String[] testQuestions = {"Abc", "def", "ghi"};
    private final String[] testAnswers = {"123", "456", "789"};
    ArrayList<Card> exampleList = new ArrayList<>();

    /**
     * Test whether the currentCard is null immediately after initialization
     */
    @Test
    public void testCurrentCardNull() {
        for (int i = 0; i<3; i++) {
            exampleList.add(new Card(testQuestions[i], testAnswers[i]));
        }
        Deck d = new Deck("title", exampleList);
        ProxyDeck p = new ProxyDeck(d);
        assertNull(p.getCurrentCard());
    }

    /**
     *   Test whether getCard returns a valid card from the deck
     */

    @Test
    public void testGetCard() {
        for (int i = 0; i<3; i++) {
            exampleList.add(new Card(testQuestions[i], testAnswers[i]));
        }
        Deck d = new Deck("title", exampleList);
        ProxyDeck p = new ProxyDeck(d);
        Card c = p.getCard();
        assertTrue(exampleList.contains(c));
    }

    /**
     * Tests whether getCard doesn't return the same card twice in a row
     * Repeat 15 times to check randomness
     */
    @Test
    public void testGetCardRepeat() {
        for (int i = 0; i<3; i++) {
            exampleList.add(new Card(testQuestions[i], testAnswers[i]));
        }
        Deck d = new Deck("title", exampleList);
        ProxyDeck p = new ProxyDeck(d);
        Card c1 = p.getCard();
        Card c2 = p.getCard();
        assertNotEquals(c1.getQuestion(), c2.getQuestion());
    }

    /**
     * Tests whether getCard continuously updates currentCard
     * and returns null when deck has been exhausted
     */
    @Test
    public void testGetCardIterateUntilEmpty() {
        for (int i = 0; i<3; i++) {
            exampleList.add(new Card(testQuestions[i], testAnswers[i]));
        }
        Deck d = new Deck("title", exampleList);
        ProxyDeck p = new ProxyDeck(d);
        for (int i = 0; i<3; i++) {
            Card c = p.getCard();
            assertEquals(c.getQuestion(), p.getCurrentCard().getQuestion());
            p.removeCurrentCard();
        }

        assertNull(p.getCard());
    }

}