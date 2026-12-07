package inspirationalQuotesTests;

import data_access.InspirationalQuoteDataAcessInterface;
import entities.InspirationalQuote;
import org.junit.jupiter.api.Test;
import use_case.candle_game.*;
import use_case.inspirational_quote.InspirationalQuoteInteractor;
import use_case.inspirational_quote.InspirationalQuoteOutputBoundary;
import use_case.inspirational_quote.InspirationalQuoteOutputData;


import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class InspirationalQuoteInteractorTest {

    /**
     * Test with a fix quote instead of API access
     */

    @Test
    void successTest() {
    InspirationalQuoteDataAcessInterface quoteData =
            new InspirationalQuoteDataAcessInterface(){
        //Artifical Data Access -> fix quote
        @Override
        public InspirationalQuote getRandomQuote(){
            return new InspirationalQuote("hope is the only thing stronger than fear",
                    "Suzanne Collins");
        }
    };

    //fake presenter
    InspirationalQuoteOutputData[] quoteOutput = new InspirationalQuoteOutputData[1];

    InspirationalQuoteOutputBoundary quotePresenter = new InspirationalQuoteOutputBoundary() {
        @Override
        public void prepareSuccessView(InspirationalQuoteOutputData inspirationalQuoteOutputData) {
            quoteOutput[0] = inspirationalQuoteOutputData;

        }
    };
    InspirationalQuoteInteractor inspirationalQuoteInteractor = new InspirationalQuoteInteractor(quoteData,
            quotePresenter);
    inspirationalQuoteInteractor.execute();

    assertNotNull(quoteOutput[0]);
    assertEquals("hope is the only thing stronger than fear", quoteOutput[0].getQuote());
    assertEquals("Suzanne Collins", quoteOutput[0].getAuthor());


    }
    @Test
    void failTest() {
        InspirationalQuoteDataAcessInterface quoteData =
                new InspirationalQuoteDataAcessInterface(){
                    //Artifical Data Access -> fix quote
                    @Override
                    public InspirationalQuote getRandomQuote(){
                        throw new RuntimeException("FALLBACK");
                    }
                };

        //fake presenter
        InspirationalQuoteOutputData[] quoteOutput = new InspirationalQuoteOutputData[1];

        InspirationalQuoteOutputBoundary quotePresenter = new InspirationalQuoteOutputBoundary() {
            @Override
            public void prepareSuccessView(InspirationalQuoteOutputData inspirationalQuoteOutputData) {
                quoteOutput[0] = inspirationalQuoteOutputData;

            }
        };
        InspirationalQuoteInteractor inspirationalQuoteInteractor = new InspirationalQuoteInteractor(quoteData,
                quotePresenter);
        inspirationalQuoteInteractor.execute();

        assertNotNull(quoteOutput[0]);
        assertEquals("A heart is a heavy Burden.", quoteOutput[0].getQuote());
        assertEquals("Howl's Moving Castle", quoteOutput[0].getAuthor());




    }

}

