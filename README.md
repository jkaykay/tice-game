# Tice - Table Dice Game

A console-based dice game for three players implemented in Java. Players take turns rolling two dice and strategically place their scores on a table to maximize their points while competing for column victories.

## 📋 Table of Contents
- [Game Overview](#game-overview)
- [How to Play](#how-to-play)
- [Features](#features)
- [Requirements](#requirements)
- [Installation & Setup](#installation--setup)
- [Running the Game](#running-the-game)
- [Game Rules](#game-rules)
- [Project Structure](#project-structure)
- [Author](#author)

## 🎮 Game Overview

Tice is a strategic dice game where three players compete to earn the highest score by wisely placing their dice rolls on a scoring table. The game features:
- **11 rounds** of gameplay
- **11 columns** (numbered 2-12) corresponding to possible dice roll sums
- **Column-based scoring** where only the highest scorer in each column gets points
- **ASCII art dice** for visual dice roll representation

## 🎯 How to Play

1. **Setup**: Three players enter their names (letters only, max 15 characters)
2. **Gameplay**: For 11 rounds:
   - Each player takes a turn rolling two dice
   - Players see an ASCII representation of their dice
   - Players choose which column (2-12) to place their roll sum
   - The game displays a live scoring table after each turn
3. **Scoring**: After all cells in a column are filled, the highest score wins that column
4. **Victory**: Player with the highest total score wins!

## ✨ Features

- **Interactive Console Interface**: User-friendly command-line gameplay
- **Visual Dice Representation**: ASCII art dice faces for each roll
- **Dynamic Scoring Table**: Live-updated table showing current game state
- **Input Validation**: Robust validation for names, commands, and column selections
- **Tie Handling**: Proper handling of tied scores and columns
- **Multiple Games**: Option to play multiple rounds consecutively
- **Column Victory Announcements**: Real-time notifications when players win columns

## 🔧 Requirements

- **Java 8 or higher**
- **NetBeans IDE** (optional, for development)
- **Apache Ant** (for building with build.xml)

## 📦 Installation & Setup

### Option 1: Clone and Compile
```bash
# Clone the repository
git clone <repository-url>
cd DiceGame

# Compile the Java source
javac -d build src/dicegame/DiceGame.java

# Run the game
java -cp build dicegame.DiceGame
```

### Option 2: Using NetBeans
1. Open NetBeans IDE
2. Open project from the DiceGame folder
3. Build and run the project (F6 to run)

### Option 3: Using Ant Build Tool
```bash
# Build the project
ant compile

# Run the game
ant run
```

## 🚀 Running the Game

After compilation, start the game:

```bash
java -cp build dicegame.DiceGame
```

Follow the on-screen prompts:
1. Enter names for all three players
2. Type 'roll' when prompted to roll dice
3. Choose a column (2-12) to place your score
4. Continue for 11 rounds
5. View final results and choose to play again or exit

## 📖 Game Rules

### Basic Gameplay
- **3 Players Required**: Game is designed for exactly three players
- **11 Rounds**: Each player gets 11 turns to roll and place scores
- **Column Selection**: Players place their dice sum (2-12) in the corresponding column
- **One Score per Column**: Each player can only use each column once

### Scoring System
- **Column Competition**: Only the highest score in each column earns points
- **Points = Column Number**: Winner of column 7 gets 7 points, column 12 gets 12 points, etc.
- **Tie Resolution**: If players tie in a column, no one gets points for that column
- **Three-way Ties**: Marked with asterisks (*) in the table

### Strategy Tips
- Higher numbered columns (10, 11, 12) are worth more points but harder to achieve
- Consider blocking opponents from high-value columns
- Balance between going for high scores and securing guaranteed points

## 📁 Project Structure

```
DiceGame/
├── src/
│   └── dicegame/
│       └── DiceGame.java          # Main game class with all logic
├── test/                          # Test directory (currently empty)
├── build.xml                      # Ant build configuration
├── .gitignore                     # Git ignore rules
└── README.md                      # This file
```

### Excluded Files (gitignored)
- `nbproject/` - NetBeans project configuration files
- `build/`, `dist/`, `bin/` - Build output directories
- `*.class` - Compiled Java classes
- `*.jar`, `*.war` - Archive files
- `manifest.mf` - JAR manifest file

### Key Methods

- `rollDie()`: Generates random dice rolls (1-6)
- `displayDie(int)`: Shows ASCII art representation of dice faces
- `calculateScores()`: Handles scoring logic and column comparisons
- `displayTable()`: Renders the current game state table
- `getName()`: Handles player name input with validation
- `main()`: Game loop and flow control

---

## 🎲 Sample Gameplay

```
Hello and welcome to Tice, the Table Dice game!
This game assumes you already know the rules. :)

So, let's begin!
Please enter Player 1's Name: Alice
Please enter Player 2's Name: Bob  
Please enter Player 3's Name: Charlie

Welcome Alice, Bob, and Charlie!

Round 1!
Alice's turn to roll the dice (type 'roll'): roll

 ------- 
| *   * |
|   *   |
| *   * |
 ------- 

 ------- 
|   *   |
|   *   |
|   *   |
 ------- 

You got a 8!

Where would you like to store your number, Alice?: 8

[Scoring table displays here]
```

---

*Enjoy playing Tice! 🎲*