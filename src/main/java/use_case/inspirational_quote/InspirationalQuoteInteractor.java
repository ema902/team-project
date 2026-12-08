package use_case.inspirational_quote;

import data_access.InspirationalQuoteDataAccessInterface;
import entities.InspirationalQuote;

/**
 * Implements the Inspirational Quote use case.
 */
public class InspirationalQuoteInteractor implements InspirationalQuoteInputBoundary {
  private static final InspirationalQuote fixQuote =
      new InspirationalQuote("A heart is a heavy Burden.",
          "Howl's Moving Castle"); // in case API call doesn't work

  private final InspirationalQuoteDataAccessInterface dataAccess;
  private final InspirationalQuoteOutputBoundary presenter;

  /**
   * Constructs and Inspirational Quote interactor.
   *
   * @param dataAccess the data access interface used to retrieve the quotes
   * @param presenter the output boundary responsible for presenting the quote
   */
  public InspirationalQuoteInteractor(InspirationalQuoteDataAccessInterface dataAccess,
                                      InspirationalQuoteOutputBoundary presenter) {
    this.dataAccess = dataAccess;
    this.presenter = presenter;
  }

  /**
   * Retrieves a random Inspirational Qupte and prepares it for display.
   * If API fails, uses a fallback quote.
   */
  @Override
  public void execute() {
    InspirationalQuote quote;
    try {
      quote = dataAccess.getRandomQuote();
    } catch (Exception e) {
      System.out.println("Quote API failed: " + e);
      e.printStackTrace();
      quote = fixQuote;

    }
    presenter.prepareSuccessView(new InspirationalQuoteOutputData(quote.getQuote(),
        quote.getAuthor()));
  }
}
