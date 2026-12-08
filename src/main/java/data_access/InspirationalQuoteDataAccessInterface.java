package data_access;

import entities.InspirationalQuote;

/**
 * Provides access to Inspirational Quotes.
 */
public interface InspirationalQuoteDataAccessInterface {
  /**
   * Retrieves a random inspirational quote.
   *
   * @return an inspirational quote with its author.
   */
  InspirationalQuote getRandomQuote();
}
