package interface_adapters.InspirationalQuote;

import use_case.inspirational_quote.InspirationalQuoteOutputBoundary;
import use_case.inspirational_quote.InspirationalQuoteOutputData;

/**
 * The Presenter for the Inspirational Quote use cases.
 */
public class InspirationalQuotePresenter implements InspirationalQuoteOutputBoundary {

  private final InspirationalQuoteViewModel inspirationalQuoteViewModel;

  /**
   * Constructs an Inspirational Quote Presenter.
   *
   * @param inspirationalQuoteViewModel the view model responsible for
   *                                    storing and updating the inspirational quote
   *                                    and author displayed in the view
   *
   */
  public InspirationalQuotePresenter(InspirationalQuoteViewModel inspirationalQuoteViewModel) {

    this.inspirationalQuoteViewModel = inspirationalQuoteViewModel;
  }

  /**
   * Prepares view model with the retrieved quote.
   *
   * @param inspirationalQuoteOutputData the data containing retrieved quote and author
   *
   */
  @Override
  public void prepareSuccessView(InspirationalQuoteOutputData inspirationalQuoteOutputData) {
    inspirationalQuoteViewModel.setQuote(inspirationalQuoteOutputData.getQuote());
    inspirationalQuoteViewModel.setAuthor(inspirationalQuoteOutputData.getAuthor());
    inspirationalQuoteViewModel.notifyStateChanged();

  }
}
