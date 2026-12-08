package use_case.inspirational_quote;

/**
 * Defines the output operations for Inspirational Quote use case.
 */
public interface InspirationalQuoteOutputBoundary {

  /**
   * Prepares the view with the successfully retrieved inspirational quote.
   *
   * @param inspirationalQuoteOutputData the output data containing the quote and the author
   */
  void prepareSuccessView(
      InspirationalQuoteOutputData inspirationalQuoteOutputData);
}
