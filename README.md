# Blackjack Solitaire — Project README

## Project Summary
This project is a Java implementation of **Blackjack Solitaire**, a single-player card-placement game. The program shuffles a standard 52-card deck, draws cards one at a time, prompts the user to place each card on a **4×5 grid** (with **4 discard slots**), and computes a final score once all **16 scoring positions** are filled. Scoring is based on Blackjack-style hand values across **4 rows** and **5 columns**, including special handling for **aces (1 or 11)**.

## Repository Structure (What Each File Does)

### `BlackjackSolitaireRunner.java`
**Entry point for the program.**  
Contains the `main` method that creates a `BlackjackSolitaire` object and starts the game by calling `play()`.

### `BlackjackSolitaire.java`
**Core game controller and game logic.**  
Responsible for:
- initializing game state (grid, discard tracking, deck)
- running the gameplay loop (draw → display → prompt → place)
- validating user input (range checks, occupied spots, discard availability)
- tracking placed vs discarded cards
- computing final score across all row/column hands
- printing the final “game over” message and score

### `Deck.java`
**Deck model and card dealing utilities.**  
Responsible for:
- creating a standard 52-card deck
- shuffling the deck at the start of the game
- providing a method to draw/deal the next card
- tracking remaining cards in the deck

### `Card.java`
**Card model (single playing card).**  
Responsible for:
- storing card rank and suit
- returning Blackjack value rules (2–10, face cards = 10; ace = 1/11 logic handled at hand level)
- providing a display string in the required format (e.g., `KH`, `3D`, `AS`)
