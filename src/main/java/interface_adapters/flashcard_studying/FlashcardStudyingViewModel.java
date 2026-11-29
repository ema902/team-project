package interface_adapters.flashcard_studying;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the FlashcardStudying View.
 */
public class FlashcardStudyingViewModel {

    private final List<FlashcardStudyingViewModelListener> listeners = new ArrayList<>();

    public static final String VIEW_NAME = "flashcard studying";

    private FlashcardStudyingState state = new FlashcardStudyingState();

    public FlashcardStudyingState getState() {
        return this.state;
    }

    public void setState(FlashcardStudyingState state) {
        this.state = state;
    }
    /**
     * Registers a listener to be notified when the Navigation Bar View Model changes.
     * @param listener the flashcardStudyingView
     */
    public void addListener(FlashcardStudyingViewModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies all listeners that the state has changed.
     */
    public void notifyStateChanged() {
        for (FlashcardStudyingViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }

}
