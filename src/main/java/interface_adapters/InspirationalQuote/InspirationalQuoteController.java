package interface_adapters.InspirationalQuote;

import use_case.inspirational_quote.InspirationalQuoteInputBoundary;

/**
 * Controller for the Inspirational Quote use case.
 */
public class InspirationalQuoteController {
  private final InspirationalQuoteInputBoundary inspirationalQuoteInputBoundary;

  /**
   * Constructor for controller for the Candle Game use case.
   *
   * @param inspirationalQuoteInputBoundary the input boundary that is responsible
   *                                        for executing the inspirational quote use case
   */
  public InspirationalQuoteController(InspirationalQuoteInputBoundary
                                          inspirationalQuoteInputBoundary) {
    this.inspirationalQuoteInputBoundary = inspirationalQuoteInputBoundary;
  }

  ;

  /**
   * Executes the inspirational quote use case.
   */

  public void execute() {
    inspirationalQuoteInputBoundary.execute();
  }
}
