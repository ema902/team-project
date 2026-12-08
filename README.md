
# Team Project
# Paw-modoro
## Team Information
### Team Members
- Ava
- Ema
- Grace
- Miray
- Sophia
---
## Domain
Education & Productivity
## Project Description
A desktop study application designed to help students manage their time and make the most of their study sessions. The app combines a customizable pomodoro timer with features for both phases of a study session: a flashcard generator and reviewer during focus periods, and a mini-game to help students recharge during their breaks. By combining all of these features in one place, the app aims to make it easier to maintain a consistent and balanced study routine without the distraction of switching between different apps.

---

## User Stories (For each group member):

### User Story 1 - Grace:
As a student, I want to start a pomodoro timer so that I can study without distractions and take a break in between.

### User Story 2 - Grace:
As a student, I want to adjust my focus and break timer durations so that my study sessions match my preferred pace.

### User Story 3 - Grace:
As a student, I want to cancel an active focus session or end a break early so that I can reset the timer if my plans change.

### User Story 4 - Grace:
As a student, I want to switch between different screens in the app so that I can study during my focus session, and play a game during my break.

### User Story 5 - Ema:
As a student, I want to generate flashcards in a timely manner so that I could study for my classes 

### User Story 6 - Ava:
As a student playing the break game, I want to receive feedback on my submitted guess so that I change my next guess to win the game.

### User Story 7 - Miray:
As a student, I want to play a game during my break so that I can wind down and relax after my study session. 

### User Story 8 - Miray:
As a student, I want to receive inspirational quotes after each game session to get my head together.  

### User Story 9 - Sophia:
As a student, I want to review my flashcards so I can remember the material. 

## Use Cases
### Use Case 1
Name: Start Timer

Primary Actor: Student 

Preconditions: 
- There is no focus or break timer currently running 
- The user is on the home screen 

Trigger: Clicking the “Start” button on the home screen

Success Outcome: The focus timer counts down to 0 and transitions to the break screen. The student can then start the break timer, which switches to the home screen when the timer finishes. 

Main Success Scenario:
1. The student clicks the “Start” button on the focus screen.
2. The system gets the student’s preferred focus and break duration from their settings. 
3. The system hides the start and adjust options, shows the cancel button, and begins counting down the focus time.
4. The system continuously updates the timer display with the remaining time.
5. When the focus timer finishes, the system switches to the break screen and displays the “Start” button.
6. The student clicks the “Start” button to begin the break.
7. The system hides the start button, shows the “End Break” button, and counts down the break time.
8. When the break timer finishes, the system returns to the focus home screen and makes the start and adjust options available again.

Extensions:
3a / 7a. The student decides to stop the session early.
- The Cancel Timer use case is triggered.

### Use Case 2
Name: Adjust Timer Settings

Primary Actor: Student 

Preconditions: 
- There is no focus or break timer currently running 
- The student is on the home screen
  
Trigger: Clicking the “Adjust” button on the home screen

Success Outcome: The focus and break durations are updated and saved. The settings window closes, and the home screen displays the saved focus duration.

Main Success Scenario:
1. The student clicks the “Adjust” button on the home screen.
2. The system opens the timer settings popup window with sliders for setting the focus duration and the break duration.
3. The student adjusts the focus and break sliders.
4. The student clicks the “Save” button.
5. The system validates and saves both durations.
6. The system closes the settings window and updates the timer display on the home screen. 

Extensions:
3a. The student closes the settings window without clicking the “Save” button.
- The system discards any unsaved changes and keeps the previous timer durations

5a. The selected focus or break duration is invalid (i.e. set to 0 minutes).
- The system displays an error message on the screen.
- The settings window remains open without saving, and the use case returns to step 3.

### Use Case 3 
Name: Cancel Current Timer

Primary Actor: Student 

Preconditions: 
- A focus or break timer is currently running 
- The student is on the home screen
  
Trigger: Clicking “Press to Cancel” during a focus session or “End Break” during a break session.

Success Outcome: The running timer stops, and the screen resets to its idle state. 

Main Success Scenario:
1. The student clicks the cancel button. 
2. The system stops the timer countdown. 
3. The system resets the timer display.
4. The system hides the cancel option and displays the “Start” button again.

### Use Case 4
Name: Navigate Application Views

Primary Actor: Student 

Preconditions: 
- The application is open and the navigation menu icon is visible in the top-left corner

Trigger: Clicking the navigation menu icon and choosing a screen.

Success Outcome: The app switches from the current screen to the selected screen. 

Main Success Scenario:
1. The student clicks the menu bar icon.
2. The system displays the list of available screens.
3. The student selects a screen to navigate to.
4. The system closes the menu and displays the selected screen.

### Use Case 5 
Name: Generating flashcards

Primary Actor: Student

Preconditions: Student has text formatted correctly (with titled bolded/underlined and body for flashcard DIRECTLY underneath)

Trigger: Clicking the generate button

Main Success Scenario:
1. Student goes to flashcard page
2. Student copies and pastes text into textbox meant for where you insert flashcards
3. Student formats accordingly 
4. Student hits generate flashcards and program generates and shows flashcards to students 
5. Student now has access to flashcards as needed

    
Extensions:
If user enters no text, message will prompt them to enter text first 
Success outcome: Student can generate flashcards successfully

### Use Case 6
Name: Evaluate Guess and Generate Feedback 

Primary Actor: Student

Preconditions: Student is playing the game.

Trigger: The student enters a guess and clicks the submit button.

Success Outcome: The student's guess is checked with secret code, candle feedback is generated for each guessed digit, game condition, past guesses and attempts remaining are updated, and the candle flame feedback is displayed to student.

Main Success Scenario:
1. Student enters 5 digit guessed code in game that is displayed in real time
2. Student submits the code via Submit button. (Invalid inputs are ignored and not written. Eg. Non-digit characters, 3 digit guesses.)
3. The system receives the guessed code.
4. The system compares the guessed code to secret code.
5. The system then generates candle colour feedback based on the placement and correctness of each digit (Unlit: Digit not in secret code, Red: Digit is in secret code but in wrong place, Orange: Digit is in secret code and in the right place.)
6. The system records the guess and feedback.
7. The system checks game conditions (Win, Loss, Ongoing) and updates it.
8. The system uses feedback to display the candle colours, past guesses, remaining attempts, and game status to the student.

Extensions: Student guesses the secret code correctly
1. The system updates the game condition to WON 
2. The system displays a winning message and displays candle colours to the student.
3. The student can quit the game and return to home view to reset their results. 

Student does not guess the secret code in 10 attempts 
1. The system updates the game condition to LOSS.
2. The system displays a game over message and displays the candle colours to the student.
3. The student can quit the game and return to the home view to reset their results.  
   
### Use Case 7
Name: Start the Candle Game 

Primary Actor: Student

Preconditions: Break Timer is on, student is in the right page

Trigger: Student clicks the button linked to the break page

Success Outcome: Game page is open, ready to work and take students input

Main Success Scenario:
1. Student clicks the button linked to the break page 
2. Program checks if Break Timer is on, if it is;
3. Game creates a secret code and a new game
4. The system opens the game window showing the candles, Break Timer, and the tries left.

Extensions:
- If Break Timer is not active then the program does not let users access the game.
- If Student clicks the quit button, program marks Game Condition as “QUIT” and student returns to the focus page
- If Student clicks the instructions button, the program shows instructions in a pop up screen.
- If Break Timer runs out before the end of the game, student gets back to the focus page

### Use Case 8

Name: Display an Inspirational Quote After a Game Session

Primary Actor: Student

Preconditions: A Candle Game session has ended.

Trigger: The game condition changes to “WON” or “LOSS”.

Success Outcome: The system displays an inspirational quote and its author on the game page right after the game session ends sure to student winning or losing the game.

Main Success Scenario:

1. Student finishes a game session by winning or losing.
2. The system detects that the game condition is “WON” or “LOSS”.
3. Then it hides the submit button,
4. Requests a random inspirational quote from the API, an inspirational quote and its author
5. Finally application displays displays the quote and author on the game page, where submit button used to be at.

Extensions:

- If the API request fails, the system does not display a retrieved quote, and displays a fallback quote instead.
- If the quote has special characters and spaces, Program formats it before displaying it.
- If the quote is too long, the system adjusts its display to fit the game page.
- Application retrieves only one inspirational quote per game session.

### Use Case 9  
Name: Studying flashcards

Primary Actor: Student 

Preconditions: Flashcards are generated properly 

Trigger: Clicking the “Knew it” or “Still Learning” button 

Main Success Scenario:
1. Student is on the flashcard page after flashcards are generated
2. Student clicks “Knew It” or “Still Learning” button
3. If “Knew It” pressed, removes flashcard from deck and if “Still Learning” is pressed, then moves flashcard to the back of the deck
4. System displays a new flashcard for the user
5. Extensions: If all flashcards are done on Step 3, then prompts student to restart/exit

---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case |
|-------------|--------------|
| Grace | Use Case 1-4 |
| Ema | Use Case 5 |
| Ava | Use Case 6 |
| Miray | Use Case 7-8|
| Sophia | Use Case 9|

## Entities
### Entity 1 - Session
<img width="589" height="503" alt="Screenshot 2026-11-28 at 1 28 29 PM" src="https://github.com/user-attachments/assets/e21287b3-3135-4f5d-af8f-ad1d90101652" />

### Entity 2 - CandleGame, Entity 3 - Guess, Entity 4 - CandleGameSession + Enums for Candle Game 
<img width="1257" height="486" alt="image" src="https://github.com/user-attachments/assets/2bf97fc8-c2eb-47f3-8d0c-d86ac750fea3" />

### Entity 5 - Deck, Entity 6 ProxyDeck, Entity 7 - DeckInterface
<img width="346" height="592" alt="image" src="https://github.com/user-attachments/assets/ff8e1f39-7cb6-4538-b3e9-3f2c727a0274" />

---
## API Usage
**API Name:**
Quotes API (API Ninjas)
**Documentation:** 
- https://api-ninjas.com/api/quotes#v2-quotes
**How it is used in the program:**
- The API is used to retrieve inspirational quotes right after a game session, whether the player wins or loses.
- The system displays the retrieved quote and its author on the game page to motivate and inspire the student.
---
## Design Diagrams
### UML Class Diagram
Start Timer UML
<img width="2796" height="1447" alt="start timer uml" src="https://github.com/user-attachments/assets/ccbad553-1e44-4db7-95ca-00d6755fca19" />

Cancel Timer UML
<img width="2574" height="1398" alt="cancel timer uml" src="https://github.com/user-attachments/assets/47d752a9-d9f0-4467-9ce1-2de799e1570e" />

Adjust Timer Settings UML
<img width="1679" height="1277" alt="timer settings uml" src="https://github.com/user-attachments/assets/a562a67c-a3cc-4fee-b2bd-03cc7bb8494b" />

Navigate Application Views UML
<img width="2118" height="1310" alt="menu bar uml" src="https://github.com/user-attachments/assets/7d0c0ce4-1443-4595-9714-aefb2c38ccab" />

Evaluate Guess UML 
<img width="2732" height="2048" alt="image" src="https://github.com/user-attachments/assets/e5e094ba-4f3b-4be5-8c5a-c11065a334c6" />

Candle Game UML 
<img width="866" height="628" alt="Screenshot 2026-12-07 at 2 41 32 PM" src="https://github.com/user-attachments/assets/c15230cc-9231-419f-8cc5-eab0f5f9d359" />

Inspirational Quotes UML
<img width="1230" height="431" alt="Screenshot 2026-12-07 at 2 39 52 PM" src="https://github.com/user-attachments/assets/c7ad5fdc-e491-47d9-8738-5d1090286281" />

Flashcard Generator UML
<img width="2972" height="1467" alt="UMLDiagram_proj" src="https://github.com/user-attachments/assets/feb9abb4-81ed-446d-baae-af521ccb6b5a" />

Flashcard Studying UML
<img width="2253" height="961" alt="image" src="https://github.com/user-attachments/assets/871c70bc-3541-4ab0-8748-904c26e99601" />




### Sequence Diagrams
Start Timer Sequence Diagram
<img width="1643" height="1035" alt="start timer sequence diagram" src="https://github.com/user-attachments/assets/5bf4f6cd-d1c1-48a3-be5c-3b609a8876d0" />

Cancel Timer Sequence Diagram
<img width="1655" height="540" alt="cancel timer sequence" src="https://github.com/user-attachments/assets/b6318ddd-e003-4919-93f7-3c8c4899d297" />

Adjust Timer Settings Sequence Diagram
<img width="1186" height="436" alt="open settings sequence" src="https://github.com/user-attachments/assets/aef9c03f-6d75-489c-9dec-02dcdebab048" />

Navigate Application Views Sequence Diagram
<img width="1319" height="452" alt="menu bar sequence" src="https://github.com/user-attachments/assets/58fdd53e-6fd7-4ce4-822f-67751f5113bf" />

Evaluate Guess Sequence Diagram
<img width="1165" height="627" alt="SequenceDiagram" src="https://github.com/user-attachments/assets/852c3389-cc63-49d2-aad2-45117c6c3e83" />

Candle Game Sequence Diagram 
<img width="1759" height="1131" alt="candlegamesequencediagram" src="https://github.com/user-attachments/assets/9716dabb-ca18-47c5-843a-eb5735ea9af3" />

Inspirational Quote Sequence Diagram
<img width="1418" height="723" alt="InspirationalQuoteStateDiagram" src="https://github.com/user-attachments/assets/98785868-aaa2-4b2f-b2ce-73f0cdb1a241" />

Flashcard Generator Sequence Diagram:
<img width="3632" height="1057" alt="IMG_5988" src="https://github.com/user-attachments/assets/21109519-340a-43bf-9dc4-3ed555602b1f" />

Flashcard Studying Sequence Diagram:
<img width="3185" height="1383" alt="Untitled" src="https://github.com/user-attachments/assets/d2ae7e6d-1c79-4556-a278-d49f17f6db38" />



---
## How to Run
1. Open the Main.java file.
2. Run the program and follow the on-screen instructions.

