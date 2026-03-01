# Color-Word Game

> Final project for **CSCI-2300 — Object-Oriented Software Design**

A fast-paced brain-training game built in Java that challenges your ability to separate what you **read** from what you **see** — inspired by the [Stroop effect](https://en.wikipedia.org/wiki/Stroop_effect).

## How to Play

Each round displays a color word (e.g. "RED") rendered in a **different** ink color (e.g. blue text). Ten color buttons are shown at the bottom of the screen. You must answer before the 10-second timer runs out.

There are two game modes:

| Mode           | What you answer                                                    |
| -------------- | ------------------------------------------------------------------ |
| **Color Mode** | Click the button matching the **ink color** of the displayed word  |
| **Text Mode**  | Click the button matching the **written word**, ignoring its color |

### Scoring

- **+10** points for a correct answer
- **−5** points for a wrong answer

After each game, if you achieve a top-3 high score you'll be prompted to enter your name. The leaderboard persists between sessions.

## Getting Started

### Prerequisites

- Java JDK 21+ (JDK 25 supported)

### Run

```bash
.\gradlew.bat run --no-daemon
```

On macOS/Linux:

```bash
./gradlew run --no-daemon
```

### Run Tests

```bash
.\gradlew.bat test --no-daemon
```

## Project Structure

```
app/src/
├── main/java/oosd/
│   ├── App.java                  # Entry point
│   ├── Controller/
│   │   └── GameController.java   # Handles user input
│   ├── GUI/
│   │   ├── GameGUI.java          # Main game screen
│   │   ├── GameOverDialog.java   # End-of-game dialog
│   │   ├── LeaderboardGUI.java   # Leaderboard screen
│   │   └── MainMenu.java         # Main menu
│   ├── Model/
│   │   ├── ColorMode.java        # Color mode logic
│   │   ├── TextMode.java         # Text mode logic
│   │   ├── GameModel.java        # Core game state & timer
│   │   ├── Word.java             # Random word/color generator
│   │   ├── Leaderboard.java      # Persistent top-3 leaderboard
│   │   └── LeaderboardEntry.java
│   └── ObserverPattern/
│       ├── Observer.java
│       └── Subject.java
└── test/java/oosd/               # JUnit tests
```

## Architecture

The project follows the **MVC** pattern with the **Observer** design pattern:

- `GameModel` acts as the `Subject`, notifying the GUI of state changes (score, timer, current word)
- `GameGUI` implements `Observer` and re-renders on every update
- `GameController` handles button click events and delegates to the model

## Built With

- **Java** with **Swing** (GUI)
- **Gradle** (build tool)
- **JUnit 4** (testing)
