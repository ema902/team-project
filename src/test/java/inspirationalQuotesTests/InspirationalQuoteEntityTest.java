package inspirationalQuotesTests;

import entities.InspirationalQuote;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InspirationalQuoteEntityTest {

    @Test
    public void getQuotetest() {
        InspirationalQuote inspirationalQuote =
                new InspirationalQuote(
                        "Try laughing. Then whatever scares you will go away",
                        "My Neighbor Totoro");
        assertEquals("Try laughing. Then whatever scares you will go away",
                inspirationalQuote.getQuote());
    }

        public void getAuthorTest() {
            InspirationalQuote inspirationalQuote =
                    new InspirationalQuote(
                            "Try laughing. Then whatever scares you will go away",
                            "My Neighbor Totoro");
            assertEquals("My Neighbor Totoro",
                    inspirationalQuote.getAuthor());
        }

        }

