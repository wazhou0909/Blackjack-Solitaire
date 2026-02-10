Overview

This project implements Blackjack Solitaire, a one-player card game inspired by Blackjack. The program lets the user play one full round, enforcing placement rules and discard limits, then calculates and displays the final score.
The player draws cards one at a time from a shuffled 52-card deck and places each card onto a 4×5 grid. Only 16 spaces are scored; 4 spaces are discard slots (ignored in scoring). 
When all 16 scoring spaces are filled, the program scores all rows and columns as Blackjack-style hands and exits.

How to Run
Compile and run using the provided runner:
javac *.java
java BlackjackSolitaireRunner

