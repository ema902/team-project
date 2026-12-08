package view;

import interface_adapters.InspirationalQuote.InspirationalQuoteController;
import interface_adapters.InspirationalQuote.InspirationalQuoteViewModel;
import interface_adapters.InspirationalQuote.InspirationalQuoteViewModelListener;
import interface_adapters.candle_game.CandleGameController;
import interface_adapters.candle_game.CandleGameViewModel;
import interface_adapters.candle_game.CandleGameViewModelListener;
import interface_adapters.candle_game.EvaluateGuessController;
import interface_adapters.home.HomeViewModel;
import interface_adapters.home.HomeViewModelListener;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

/**
 * The View for when the user first enters the game.
 * Provides the game interface.
 */
public class CandleGameView
    implements ActionListener, CandleGameViewModelListener, InspirationalQuoteViewModelListener {

  // Constants
  private static final int ATTEMPTS_REMAIN_X = 75;
  private static final int ATTEMPTS_REMAIN_Y = 80;
  private static final int ATTEMPTS_REMAIN_WIDTH = 500;
  private static final int ATTEMPTS_REMAIN_HEIGHT = 35;
  private static final float ATTEMPTS_REMAIN_FONT_SIZE = 48f;
  private static final int QUIT_X = 10;
  private static final int QUIT_Y = 10;
  private static final int QUIT_WIDTH = 100;
  private static final int QUIT_HEIGHT = 50;
  private static final float QUIT_FONT_SIZE = 30f;
  private static final int INSTRUCTIONS_X = 10;
  private static final int INSTRUCTIONS_Y = 70;
  private static final int INSTRUCTIONS_WIDTH = 50;
  private static final int INSTRUCTIONS_HEIGHT = 50;
  private static final float INSTRUCTIONS_FONT_SIZE = 30f;
  private static final int SUBMIT_X = 340;
  private static final int SUBMIT_Y = 460;
  private static final int SUBMIT_WIDTH = 120;
  private static final int SUBMIT_HEIGHT = 50;
  private static final float SUBMIT_FONT_SIZE = 30f;
  private static final int BACKGROUND_WIDTH = 800;
  private static final int BACKGROUND_HEIGHT = 600;
  private static final int LABEL_SIZE = 5;
  private static final int LABEL_X = 70;
  private static final int LABEL_X_SHIFT = 150;
  private static final int LABEL_Y = 370;
  private static final int LABEL_WIDTH = 60;
  private static final int LABEL_HEIGHT = 30;
  private static final float LABEL_FONT_SIZE = 30f;
  private static final int FLAME_SIZE = 5;
  private static final int FLAME_X = 3;
  private static final int FLAME_X_SHIFT = 150;
  private static final int FLAME_Y = 250;
  private static final int FLAME_WIDTH = 150;
  private static final int FLAME_HEIGHT = 100;
  private static final int ATTEMPTS_SIZE = 10;
  private static final int DIGIT_SIZE = 5;
  private static final int ATTEMPTS_X = 720;
  private static final int ATTEMPTS_X_SHIFT = 10;
  private static final int ATTEMPTS_Y = 20;
  private static final int ATTEMPTS_Y_SHIFT = 20;
  private static final int ATTEMPTS_WIDTH = 200;
  private static final int ATTEMPTS_HEIGHT = 20;
  private static final float ATTEMPTS_FONT_SIZE = 30f;
  private static final int TIMER_X = 285;
  private static final int TIMER_WIDTH = 225;
  private static final int TIMER_HEIGHT = 85;
  private static final int MESSAGE_X = 20;
  private static final int MESSAGE_Y = 30;
  private static final int MESSAGE_WIDTH = 700;
  private static final int MESSAGE_HEIGHT = 500;
  private static final int INSTRUCTIONS_BOX_X = 400;
  private static final int INSTRUCTIONS_BOX_Y = 300;
  private static final int INSTRUCTIONS_LAYOUT_HGAP = 10;
  private static final int INSTRUCTIONS_LAYOUT_VGAP = 10;
  private static final float INSTRUCTIONS_TITLE_FONT_SIZE = 20f;

  private static final int TITLE_ORANGE_COLOUR_R = 74;
  private static final int TITLE_ORANGE_COLOUR_G = 50;
  private static final int TITLE_ORANGE_COLOUR_B = 35;
  private static final int TITLE_MAROON_COLOUR_R = 90;
  private static final int TITLE_MAROON_COLOUR_G = 27;
  private static final int TITLE_MAROON_COLOUR_B = 27;

  private static final int INSTRUCTIONS_TITLE_X = 720;
  private static final int INSTRUCTIONS_TITLE_Y = 10;
  private static final int INSTRUCTIONS_TITLE_WIDTH = 200;
  private static final int INSTRUCTIONS_TITLE_HEIGHT = 20;
  private static final int TITLE_BORDER_TOP = 15;
  private static final int TITLE_BORDER_LEFT = 10;
  private static final int TITLE_BORDER_BOTTOM = 10;
  private static final int TITLE_BORDER_RIGHT = 10;
  private static final float INSTRUCTIONS_TEXT_FONT_SIZE = 20f;

  private static final int BEIGE_COLOUR_R = 218;
  private static final int BEIGE_COLOUR_G = 172;
  private static final int BEIGE_COLOUR_B = 99;
  private static final int BROWN_COLOUR_R = 54;
  private static final int BROWN_COLOUR_G = 37;
  private static final int BROWN_COLOUR_B = 20;

  private static final int BORDER_TOP = 15;
  private static final int BORDER_LEFT = 15;
  private static final int BORDER_BOTTOM = 15;
  private static final int BORDER_RIGHT = 15;

  private static final int FLAME_ORANGE_COLOUR_R = 255;
  private static final int FLAME_ORANGE_COLOUR_G = 117;
  private static final int FLAME_ORANGE_COLOUR_B = 24;
  private static final int FLAME_RED_COLOUR_R = 179;
  private static final int FLAME_RED_COLOUR_G = 27;
  private static final int FLAME_RED_COLOUR_B = 27;

  // Instance Variables
  /**
   * The View Model for the Home page.
   */
  private final HomeViewModel homeViewModel;
  /**
   * The View Model for the Home page.
   */
  private final InspirationalQuoteViewModel inspirationalQuoteViewModel;
  /**
   * The View Model for the Game page.
   */
  private final CandleGameViewModel candleGameViewModel;
  /**
   * The Controller for the Evaluate Guess use case.
   */
  private EvaluateGuessController evaluateGuessController;
  /**
   * The Controller for the Candle Game logic use case.
   */
  private CandleGameController candleGameController;
  /**
   * The Controller for the Inspiration Quote.
   */
  private InspirationalQuoteController inspirationalQuoteController;
  /**
   * A 2D array of labels displaying the user's past attempts.
   */
  private final JLabel[][] attempts;
  /**
   * The label displaying the remaining attempts of a user.
   */
  private final JLabel attemptsRemaining;
  /**
   * The label displaying the background of the game.
   */
  private final JLabel backGround;
  /**
   * An array of labels displaying the colour of the candle flames.
   */
  private final JLabel[] candleFlames;
  /**
   * The label displaying the final game message.
   */
  private final JLabel message;
  /**
   * The label displaying the inspiration quote.
   */
  private final JTextPane inspirationalQuote;
  /**
   * The label displaying the inspiration quote author.
   */
  private final JLabel inspQuoteAuthor;
  /**
   * An array of text fields where the user enters guess.
   */
  private final JTextField[] numberBoxes;
  /**
   * The image icon representing a bright candle flame.
   */
  private final ImageIcon brightCandle =
      new ImageIcon("src/images/ORANGE_FLAME.png");
  /**
   * The image icon representing a dim candle flame.
   */
  private final ImageIcon dimCandle =
      new ImageIcon("src/images/RED_FLAME.png");
  /**
   * The image icon representing when the user wins.
   */
  private final ImageIcon winMessage =
      new ImageIcon("src/images/WIN_MESSAGE.PNG");
  /**
   * The image icon representing when the user loses.
   */
  private final ImageIcon lossMessage =
      new ImageIcon("src/images/END_MESSAGE.PNG");
  /**
   * A button that allows the user to quit the game.
   *
   */
  private final JButton quitButton;
  /**
   * A button that allows the user to open the instructions panel.
   */
  private final JButton instructionsButton;
  /**
   * A button that allows the user to submit a guess.
   */
  private final JButton submitButton;
  /**
   * A button that allows the user to submit a guess.
   */
  private final JPanel mainPanel;

  /**
   * Boolean parameter that stores the information of whether a quote already requested or not.
   * So that only one quote will be requested per game.
   */
  private boolean quoteRequested = false;

  /**
   * Constructs the Candle Game View.
   * Initializes all it's components,
   * and connects the View to the Controller
   *
   * @param candleGameViewModel         for the CandleGameViewModel
   * @param homeViewModel               for the HomeViewModel
   * @param inspirationalQuoteViewModel for the InspirationQuoteViewModel
   */
  public CandleGameView(final CandleGameViewModel candleGameViewModel,
                        final HomeViewModel homeViewModel,
                        final InspirationalQuoteViewModel inspirationalQuoteViewModel) {
    this.homeViewModel = homeViewModel;
    this.inspirationalQuoteViewModel = inspirationalQuoteViewModel;
    this.candleGameViewModel = candleGameViewModel;
    this.candleGameViewModel.addListener(this);
    this.inspirationalQuoteViewModel.addListener(this);
    mainPanel = new JPanel();
    mainPanel.setLayout(null);

    // Attempts Remaining Tracker
    attemptsRemaining = new JLabel("10");
    attemptsRemaining.setBounds(ATTEMPTS_REMAIN_X, ATTEMPTS_REMAIN_Y,
        ATTEMPTS_REMAIN_WIDTH, ATTEMPTS_REMAIN_HEIGHT);
    attemptsRemaining.setFont(FontManager.getWinkle(ATTEMPTS_REMAIN_FONT_SIZE));
    mainPanel.add(attemptsRemaining);

    // Quit Button
    quitButton = new JButton("QUIT");
    quitButton.setBounds(QUIT_X, QUIT_Y, QUIT_WIDTH, QUIT_HEIGHT);
    quitButton.setFont(FontManager.getWinkle(24));
    quitButton.setBackground(Color.decode("#362514"));
    quitButton.setForeground(Color.WHITE);
    quitButton.addActionListener(this);
    quitButton.setOpaque(true);
    quitButton.setBorderPainted(false);
    mainPanel.add(quitButton);

    // Instructions Button
    instructionsButton = new JButton("?");
    instructionsButton.setBounds(INSTRUCTIONS_X, INSTRUCTIONS_Y,
        INSTRUCTIONS_WIDTH, INSTRUCTIONS_HEIGHT);
    instructionsButton.setFont(FontManager.getWinkle(12));
    instructionsButton.setBackground(Color.decode("#362514"));
    instructionsButton.setForeground(Color.WHITE);
    instructionsButton.addActionListener(this);
    instructionsButton.setOpaque(true);
    instructionsButton.setBorderPainted(false);
    mainPanel.add(instructionsButton);

    // Submit Button
    submitButton = new JButton("SUBMIT");
    submitButton.setBounds(SUBMIT_X, SUBMIT_Y, SUBMIT_WIDTH, SUBMIT_HEIGHT);
    submitButton.setFont(FontManager.getWinkle(24));
    submitButton.setBackground(Color.decode("#362514"));
    submitButton.setForeground(Color.WHITE);
    submitButton.addActionListener(this);
    submitButton.setOpaque(true);
    submitButton.setBorderPainted(false);
    mainPanel.add(submitButton);

    // Background
    backGround = new JLabel(new ImageIcon("src/images/CANDLE_GAME_BG.png"));
    backGround.setBounds(0, 0, BACKGROUND_WIDTH, BACKGROUND_HEIGHT);
    mainPanel.add(backGround);
    // Make sure it is the bottom Layer
    mainPanel.setComponentZOrder(backGround, mainPanel.getComponentCount() - 1);

    // Number Boxes
    numberBoxes = new JTextField[LABEL_SIZE];
    for (int i = 0; i < numberBoxes.length; i++) {
      numberBoxes[i] = new JTextField();
      numberBoxes[i].setBounds(LABEL_X + (i * LABEL_X_SHIFT),
          LABEL_Y, LABEL_WIDTH, LABEL_HEIGHT);
      numberBoxes[i].setFont(FontManager.getWinkle(LABEL_FONT_SIZE));
      numberBoxes[i].setHorizontalAlignment(SwingConstants.CENTER);
      mainPanel.add(numberBoxes[i]);
    }
    // Only 1 digit per box and goes to next box after you type

    for (int i = 0; i < numberBoxes.length; i++) {
      final int currentIndex = i;
      numberBoxes[i].addKeyListener(new KeyAdapter() {
        @Override
        public void keyTyped(final KeyEvent e) {
          char digit = e.getKeyChar();
          if (!Character.isDigit(digit)
              || !numberBoxes[currentIndex].getText().isEmpty()) {
            e.consume();
          }
        }

        @Override
        public void keyPressed(final KeyEvent e) {
          int index = Arrays.asList(numberBoxes).indexOf(e.getSource());
          if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE
              && numberBoxes[index].getText().isEmpty() && index > 0) {
            numberBoxes[index - 1].setText("");
            numberBoxes[index - 1].requestFocus();
            e.consume();
          }

        }

        @Override
        public void keyReleased(final KeyEvent e) {
          if (!numberBoxes[currentIndex].getText().isEmpty()
              && currentIndex < numberBoxes.length - 1
              && Character.isDigit(e.getKeyChar())) {
            numberBoxes[currentIndex + 1].requestFocusInWindow();
          }
        }
      });
    }

    // Inspirational Quote
    inspirationalQuote = new JTextPane();
    inspirationalQuote.setBounds(40, 460, 720, 40);
    inspirationalQuote.setFont(FontManager.getWinkle(18f));
    inspirationalQuote.setForeground(Color.decode("#362514"));
    inspirationalQuote.setEditable(false);
    inspirationalQuote.setOpaque(false);
    inspirationalQuote.setFocusable(false); // so it will not draw its own background

    StyledDocument doc = inspirationalQuote.getStyledDocument(); // doc is what manages the doc
    SimpleAttributeSet center = new SimpleAttributeSet(); // new stying parameters object
    StyleConstants.setAlignment(center, StyleConstants.ALIGN_CENTER);
    doc.setParagraphAttributes(0, doc.getLength(), center, false);
    // 0 is where the styling begins, and "doc.getLength()" where it ends.
    // "false" is not to overwrite anything

    inspirationalQuote.setVisible(false);
    mainPanel.add(inspirationalQuote);
    // mainPanel.setComponentZOrder(inspirationalQuote, 0);
    // mainPanel.setComponentZOrder(backGround, mainPanel.getComponentCount() - 1);

    inspQuoteAuthor = new JLabel("", JLabel.CENTER);
    inspQuoteAuthor.setBounds(40, 490, 720, 30);
    inspQuoteAuthor.setFont(FontManager.getWinkle(18f));
    inspQuoteAuthor.setForeground(Color.decode("#362514"));
    inspQuoteAuthor.setVisible(false);
    mainPanel.add(inspQuoteAuthor);
    mainPanel.setComponentZOrder(inspirationalQuote, 0);
    mainPanel.setComponentZOrder(backGround, mainPanel.getComponentCount() - 1);

    // Candle Flames
    candleFlames = new JLabel[FLAME_SIZE];
    for (int i = 0; i < candleFlames.length; i++) {
      candleFlames[i] = new JLabel();
      candleFlames[i].setBounds(FLAME_X + (i * FLAME_X_SHIFT),
          FLAME_Y, FLAME_WIDTH, FLAME_HEIGHT);
      mainPanel.add(candleFlames[i]);
      mainPanel.setComponentZOrder(backGround, mainPanel.getComponentCount() - 1);
    }

    // Attempts Recorded
    attempts = new JLabel[ATTEMPTS_SIZE][DIGIT_SIZE];
    for (int i = 0; i < attempts.length; i++) {
      for (int c = 0; c < attempts[i].length; c++) {
        attempts[i][c] = new JLabel();
        attempts[i][c].setBounds(ATTEMPTS_X + (c * ATTEMPTS_X_SHIFT),
            ATTEMPTS_Y + (i * ATTEMPTS_Y_SHIFT),
            ATTEMPTS_WIDTH, ATTEMPTS_HEIGHT);
        attempts[i][c].setFont(FontManager.getWinkle(ATTEMPTS_FONT_SIZE));
        mainPanel.add(attempts[i][c]);
      }
    }
    mainPanel.setComponentZOrder(backGround, mainPanel.getComponentCount() - 1);

    // Initializes the game as soon as it opens
    mainPanel.addComponentListener(new ComponentAdapter() {
      @Override
      public void componentShown(final ComponentEvent e) {
        if (candleGameController != null) {
          candleGameController.initGame();
        }
      }
    });

    // Adds the timer to the view
    TimerDisplayPanel timerPanel = new TimerDisplayPanel(homeViewModel);
    timerPanel.setBounds(TIMER_X, 0, TIMER_WIDTH, TIMER_HEIGHT);
    mainPanel.add(timerPanel);
    mainPanel.setComponentZOrder(backGround, mainPanel.getComponentCount() - 1);

    // Initialize the message when you win or lose the game
    message = new JLabel();
    message.setBounds(MESSAGE_X, MESSAGE_Y, MESSAGE_WIDTH, MESSAGE_HEIGHT);
    mainPanel.add(message);
    mainPanel.setComponentZOrder(backGround, mainPanel.getComponentCount() - 1);

    // quitting the game due to timer
    homeViewModel.addListener(new HomeViewModelListener() {
      private boolean wasRunning = false;
      private String lastSessionType = "focus";

      @Override
      public void stateChanged() {
        final boolean timeContinue = homeViewModel.getState().isTimerRunning();
        final boolean breakEnded = wasRunning && !timeContinue
            && "break".equals(lastSessionType);

        if (breakEnded && candleGameController != null
            && mainPanel.isShowing()) {
          SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
              candleGameController.timerExpired();
            }
          });
        }
        if (timeContinue) {
          lastSessionType = homeViewModel.getState().getSessionType();
        }
        wasRunning = timeContinue;
      }
    });
  }

  @Override
  public void actionPerformed(final ActionEvent e) {
    if (e.getSource() == instructionsButton) {
      instructionsOpen();
    } else if (e.getSource() == quitButton) {
      if (candleGameController != null) {
        candleGameController.quitGame();
      }
    } else if (e.getSource() == submitButton) {
      StringBuilder guess = new StringBuilder();
      for (JTextField box : numberBoxes) {
        String digit = box.getText();

        // Make sure it has a digit and from 0-9
        if (!digit.matches("\\d") || digit.isEmpty()) {
          return;
        }
        guess.append(digit);
      }

      // Needs to keep submission
      if (evaluateGuessController != null) {
        evaluateGuessController.execute(guess.toString());
      }
    }
  }

  /**
   * Resets the Candle Game.
   */

  public void candleGameReset() {
    for (JLabel flames : candleFlames) { // null the candles
      flames.setIcon(null);
    }
    for (JTextField boxes : numberBoxes) { // set the guess boxes empty
      boxes.setText("");
    }
    for (JLabel[] row : attempts) { // remove the displayed attempts
      for (JLabel attempt : row) {
        attempt.setText("");
      }

    }

    // clearing the API so we can request it from the start next time
    inspirationalQuote.setText("");
    inspQuoteAuthor.setText("");
    inspirationalQuote.setVisible(false);
    inspQuoteAuthor.setVisible(false);
    quoteRequested = false;

    submitButton.setVisible(true);

  }

  /**
   * Opens the instructions.
   */
  private void instructionsOpen() {
    JFrame instructionsFrame = new JFrame("Instructions for Light it Up!");
    instructionsFrame.setMinimumSize(
        new java.awt.Dimension(INSTRUCTIONS_BOX_X, INSTRUCTIONS_BOX_Y));
    JLabel instructionsTitle =
        new JLabel("How to Play Light it Up", SwingConstants.CENTER);

    instructionsFrame.setLayout(
        new BorderLayout(INSTRUCTIONS_LAYOUT_HGAP, INSTRUCTIONS_LAYOUT_VGAP));
    instructionsTitle.setFont(
        FontManager.getWinkle(INSTRUCTIONS_TITLE_FONT_SIZE));
    instructionsTitle.setForeground(
        new Color(TITLE_ORANGE_COLOUR_R,
            TITLE_ORANGE_COLOUR_G,
            TITLE_ORANGE_COLOUR_B));
    instructionsTitle.setBackground(
        new Color(TITLE_MAROON_COLOUR_R,
            TITLE_MAROON_COLOUR_G,
            TITLE_MAROON_COLOUR_B));
    instructionsTitle.setBounds(
        INSTRUCTIONS_TITLE_X, INSTRUCTIONS_TITLE_Y,
        INSTRUCTIONS_TITLE_WIDTH, INSTRUCTIONS_TITLE_HEIGHT);
    instructionsTitle.setBorder(
        BorderFactory.createEmptyBorder(
            TITLE_BORDER_TOP, TITLE_BORDER_LEFT,
            TITLE_BORDER_BOTTOM, TITLE_BORDER_RIGHT));


    JTextArea instructions = new JTextArea(
        "GOAL\n"
            +
            "   - You have 10 attempts to guess a 5 digit code on each candle.\n"
            +
            "   - If you can guess the code in 10 attempts, you win the game. \n"
            +
            "   - If you do not guess the code in 10 attempts, you lose the game. \n"
            +
            "\n"
            +
            "Secret Code\n"
            +
            "   - The code is 5 digits from 0-9. \n"
            +
            "   - More than 2 of the same numbers are possible.\n "
            +
            "       - Examples: 11111, 11222, 11345. \n\n"
            +
            "Colours\n"
            +
            "   - The colours of the flames on each candle have different representations: \n\n"
            +
            "    Orange flame: \n"
            +
            "       - Represents a bright candle and the digit is on the correct candle.\n\n"
            +
            "    Red flame: \n"
            +
            "      - Represents a dim candle and the digit is in the code, "
            +
            "but on the wrong candle.\n"
            +
            "        - REMEMBER: As long as the candle is dim, the code is in it.\n\n"
            +
            "        - Example Code 12325 and Guess: 12225.\n"
            +
            "        - The returned feedback would be: bright, bright, dim, bright, bright.\n"
            +
            "           - All the 2's are covered "
            +
            "but since the 2 itself is in the code, the middle 2 will still display dim.\n\n"
            +
            "    No flame:\n"
            +
            "       - Represents that the candle is snuffed "
            +
            "and the digit is not on any character.\n\n"
            +
            "Submitting a Guess \n"
            +
            " - You can type in the digit in the label, numbers from 0-9.\n"
            +
            " - Once you type a digit, it automatically moves to the next box. \n"
            +
            " - You can press the backspace key on the label to delete a digit. \n"
            +
            " - Click the SUBMIT button to submit a guess\n"
            +
            "\n"
            +
            "Other information\n"
            +
            "   - Previous guesses appear on the right side of the screen\n"
            +
            "   - The colour of each digit corresponds to the candle feedback\n"
            +
            "   - Your attempts are displayed beside the ? in the game window\n"
            +
            "   - Click ? button to view the instructions again\n"
            +
            "   - Click the navigation bar to return to other windows."
    );

    instructions.setFont(FontManager.getWinkle(INSTRUCTIONS_TEXT_FONT_SIZE));
    instructions.setEditable(false);
    instructions.setLineWrap(true);
    instructions.setWrapStyleWord(true);
    instructions.setBackground(
        new Color(BEIGE_COLOUR_R, BEIGE_COLOUR_G, BEIGE_COLOUR_B));
    instructions.setForeground(
        new Color(BROWN_COLOUR_R, BROWN_COLOUR_G, BROWN_COLOUR_B));
    instructions.setBorder(
        BorderFactory.createEmptyBorder(BORDER_TOP, BORDER_LEFT,
            BORDER_BOTTOM, BORDER_RIGHT));

    JScrollPane scrollPane = new JScrollPane(instructions);
    scrollPane.setBorder(BorderFactory.createEmptyBorder());
    instructionsFrame.add(instructionsTitle, BorderLayout.NORTH);
    instructionsFrame.add(scrollPane, BorderLayout.CENTER);

    instructionsFrame.setDefaultCloseOperation(
        WindowConstants.DISPOSE_ON_CLOSE);
    instructionsFrame.setLocationRelativeTo(mainPanel);
    instructionsFrame.setVisible(true);
  }

  @Override
  public void candleGameStateChanged() {
    // Reset
    if (candleGameViewModel.getPastGuesses().isEmpty()) {
      candleGameReset();
    }
    updateCandles(candleGameViewModel.getCandleFeedback());
    attemptsRemaining.setText(
        String.valueOf(candleGameViewModel.getAttemptsRemaining()));
    printPastGuesses(candleGameViewModel.getPastGuesses(),
        candleGameViewModel.getPastFeedback());
    updateGameCondition(candleGameViewModel.getGameCondition());
  }

  @Override
  public void inspirationalQuoteStateChanged() {
    String quote = inspirationalQuoteViewModel.getQuote();
    String author = inspirationalQuoteViewModel.getAuthor();

    if (quote == null || quote.isEmpty()) {
      inspirationalQuote.setVisible(false);
      inspQuoteAuthor.setVisible(false);
      return;

    }

    // cleaning
    String formattedQuote =
        quote.replace("\u2018", "'")
            .replace("\u2019", "'")
            .replaceAll("\\s+", " ").trim();
    // u2018 left curl u2019 right curl apostrophe

    int fontSize = 18;

    if (quote.length() > 150) {
      fontSize = 15;
    }
    if (quote.length() > 200) {
      fontSize = 13;
    }
    inspirationalQuote.setFont(FontManager.getWinkle(fontSize));

    // so that any whitespace character will be replaced by " "
    inspirationalQuote.setText(formattedQuote);
    inspQuoteAuthor.setText("- " + author);

    inspirationalQuote.setVisible(true);
    inspQuoteAuthor.setVisible(true);


  }

  /**
   * Updates the images of the flames for each candle.
   *
   * @param feedback the list containing the candle type of each candle.
   */
  private void updateCandles(final List<String> feedback) {
    for (int i = 0; i < feedback.size(); i++) {
      if (feedback.get(i).equals("BRIGHT")) {
        candleFlames[i].setIcon(brightCandle);
      } else if (feedback.get(i).equals("DIM")) {
        candleFlames[i].setIcon(dimCandle);
      } else {
        candleFlames[i].setIcon(null);
      }
    }
  }

  /**
   * Prints the past guesses with corresponding color of candle flame.
   *
   * @param guesses  the nested list containing the digit for each guess.
   * @param feedback the nested list containing the candle type of each digit in the guess.
   */
  private void printPastGuesses(final List<List<String>> guesses,
                                final List<List<String>> feedback) {
    for (int i = 0; i < guesses.size(); i++) {
      for (int c = 0; c < guesses.get(i).size(); c++) {
        String digit = guesses.get(i).get(c);
        String candleType = feedback.get(i).get(c);

        if (candleType.equals("BRIGHT")) {
          attempts[i][c].setForeground(
              new Color(FLAME_ORANGE_COLOUR_R,
                  FLAME_ORANGE_COLOUR_G,
                  FLAME_ORANGE_COLOUR_B));
        } else if (candleType.equals("DIM")) {
          attempts[i][c].setForeground(
              new Color(FLAME_RED_COLOUR_R,
                  FLAME_RED_COLOUR_G,
                  FLAME_RED_COLOUR_B));
        } else {
          attempts[i][c].setForeground(Color.DARK_GRAY);
        }
        attempts[i][c].setText(digit);
      }
    }
  }

  /**
   * Updates the game condition of the game.
   *
   * @param gameCondition the game condition of the game.
   */
  private void updateGameCondition(final String gameCondition) {
    if (gameCondition.equals("WON")) {
      message.setIcon(winMessage);
      // Handles removing button after condition is reached
      submitButton.setEnabled(false);
      submitButton.setVisible(false);

      if (!quoteRequested && inspirationalQuoteController != null) {
        quoteRequested = true;
        inspirationalQuoteController.execute();
      }

    } else if (gameCondition.equals("LOSS")) {
      message.setIcon(lossMessage);
      // Handles removing button after condition is reached
      submitButton.setEnabled(false);
      submitButton.setVisible(false);

      if (!quoteRequested && inspirationalQuoteController != null) {
        quoteRequested = true;
        inspirationalQuoteController.execute();
      }
    } else {
      message.setIcon(null);
      submitButton.setEnabled(true);
    }
  }

  /**
   * Sets the controller to be the controller for the Evaluate Guess use case.
   *
   * @param evaluateGuessController is the evaluateGuessController
   */
  public void setEvaluateGuessController(
      final EvaluateGuessController evaluateGuessController) {
    this.evaluateGuessController = evaluateGuessController;
  }

  /**
   * Sets the controller to be controller for the Candle Game Logic use case.
   *
   * @param candleGameController is the candleGameController
   */
  public void setCandleGameController(
      final CandleGameController candleGameController) {
    this.candleGameController = candleGameController;
  }

  /**
   * Sets the controller to be controller for the Inspiration Quote use case.
   *
   * @param inspirationalQuoteController is the inspirationalQuoteController.
   */
  public void setInspirationalQuoteController(
      InspirationalQuoteController inspirationalQuoteController) {
    this.inspirationalQuoteController = inspirationalQuoteController;
  }

  /**
   * Get the Main panel.
   *
   * @return the main panel.
   */
  public JPanel getMainPanel() {
    return mainPanel;
  }

}