package interface_adapters.flashcard_generator;

import java.util.ArrayList;
import java.util.List;

/**
 * View model for the flashcard generator use case.
 */

public class FlashcardGeneratorViewModel {

  public static final String VIEW_NAME = "flashcard generator";
  private final List<FlashcardGeneratorViewModelListener> listeners;
  private FlashcardGeneratorState state;

  /**
   * Constructs the ViewModel for the flashcard generator use case.
   */
  public FlashcardGeneratorViewModel() {
    this.state = new FlashcardGeneratorState("", false);
    this.listeners = new ArrayList<>();

  }

  /**
   * Returns the state for view model in flashcard generator use case.
   *
   * @return the current state of the ViewModel
   */
  public FlashcardGeneratorState getState() {
    return this.state;
  }

  /**
   * Add new listener to listeners in ViewModel.
   *
   * @param listener the listener to be added
   */
  public void addListener(FlashcardGeneratorViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies ViewModel that state changed.
   */
  public void notifyStateChanged() {
    for (FlashcardGeneratorViewModelListener listener : listeners) {
      listener.stateChanged();
    }

  }
}
