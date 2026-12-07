package use_case.flashcard_generator;

import java.util.List;

/**
 * Stores TextPieces provided as InputData for flashcard generation use case.
 *
 */
public class FlashcardGeneratorInputData {
  private final List<TextPiece> listTextPiece;

  /**
   * The InputData for the flashcard generator use case.
   *
   * @param listTextPiece the list of text pieces
   */
  public FlashcardGeneratorInputData(List<TextPiece> listTextPiece) {
    this.listTextPiece = listTextPiece;
  }

  /**
   * Returns the list of text pieces in InputData.
   *
   * @return the list of text pieces
   */
  public List<TextPiece> getListTextPiece() {
    return this.listTextPiece;
  }

  /**
   * A class that keeps track of bolded/unbolded text.
   */
  public static class TextPiece {
    private final boolean isBold;
    private String text;

    /**
     * An object that represents a piece of text and whether it is bolded.
     *
     * @param text the content of the text piece
     * @param isBold whether the text is bolded
     */
    public TextPiece(String text, boolean isBold) {
      this.text = text;
      this.isBold = isBold;

    }

    /**
     * Gets the current text in TextPiece.
     *
     * @return the current text
     */
    public String getText() {
      return this.text;
    }

    /**
     * Sets the text in TextPiece.
     *
     * @param text the new text
     */
    public void setText(String text) {
      this.text = text;
    }

    /**
     * Returns whether text in TextPiece is bolded.
     *
     * @return true if the text is bolded, false otherwise
     */
    public boolean isBold() {
      return this.isBold;
    }

  }

}
