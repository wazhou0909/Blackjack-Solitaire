import java.util.Arrays;

public class BlackjackSolitaireRunner {
    public static void main(String[] args){
        Card myCard = new Card();
        myCard.singleCard();
        System.out.println(myCard.singleCard());
        BlackjackSolitaire  display = new  BlackjackSolitaire ();
        System.out.println(Arrays.deepToString(display.displayState()));
        display.changeState();
        System.out.println(Arrays.deepToString(display.displayState()));
        finalScores fs = new finalScores(display); // pass the finished game board
        int result = fs.finalScores();           // now it scores correctly
        System.out.println("Final result: " + result);
    }
}



// there will be total of 20 spots need to be filled
// 4 disp

/*
1: Display the initial state of the game.
2: draw a card

3: show current state(1-16 only); A discarded card is not displayed; "Discards remaining: x"
    - a card can be represented as a String consisting of its rank and its suit.
    - The King of Hearts would be "KH" and the Three of Diamonds would be "3D".
    - When displaying the current grid state to the player, empty spaces should be represented by their number and filled spaces should be represented by a card

4: ask user where to place the card
    - The user will specify which place they’d like to put the card by entering the number of the corresponding spot (1-20 where 17-20 are discard slots).
    - If the user tries to play a card by entering the number of a spot that’s already filled, you should print an error message and repeat the prompt.
    - If the user tries to play a card to a spot that doesn’t exist (a number that’s not in the acceptable range or some other bad input), print an error message and repeat the prompt.

5: place the card on the grid ( pick from 1-20)

6: repeat until all 16 spots have been filled (1-16 card) ; (17, 18, 19, 20) are discard slots

7: when game is over:20 spots has all been filled
    - display a final message that includes the score of your table as well as a general notification that the game is over
    - "Game over! You scored 30 points."
*/



