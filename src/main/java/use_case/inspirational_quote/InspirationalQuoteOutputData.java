package use_case.inspirational_quote;

/**
 * Output Data for Inspirational Quote use case.
 */
public class InspirationalQuoteOutputData {
  private String quote;
  private String author;

  /**
   * Constructs the output data for the flashcard generator use case.
   *
   * @param quote retrieved inspirational quote
   * @param author retrieved author
   */
  public InspirationalQuoteOutputData(String quote, String author) {
    this.quote = quote;
    this.author = author;
  }

  /**
   * Gets the quote.
   *
   * @return the quote
   */
  public String getQuote() {
    return quote;
  }

  /**
   * Gets the author.
   *
   * @return the author
   */
  public String getAuthor() {
    return author;
  }

}
