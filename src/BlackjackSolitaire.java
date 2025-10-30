import java.util.Arrays;
import java.util.Scanner;

public class BlackjackSolitaire {
    public String[][] state = new String[4][5];
    Deck deck = new Deck();
    Card currentCard = new Card();

    public BlackjackSolitaire() {
        currentCard.shuffleCard();
        this.state[0][0] = "1";
        this.state[0][1] = "2";
        this.state[0][2] = "3";
        this.state[0][3] = "4";
        this.state[0][4] = "5";
        this.state[1][0] = "6";
        this.state[1][1] = "7";
        this.state[1][2] = "8";
        this.state[1][3] = "9";
        this.state[1][4] = "10";
        this.state[2][0] = " ";
        this.state[2][1] = "11";
        this.state[2][2] = "12";
        this.state[2][3] = "13";
        this.state[2][4] = " ";
        this.state[3][0] = " ";
        this.state[3][1] = "14";
        this.state[3][2] = "15";
        this.state[3][3] = "16";
        this.state[3][4] = " ";
    }
    public String[][] displayState() {
        return state;
    }

    int remaining = 4;
    int filled = 0;
    public String[][] changeState() {
        String current = currentCard.singleCard();
        Scanner inputReader = new Scanner(System.in);

        while (filled < 16) {
            showBoard();
            System.out.println("Current card you draw is " + current);
            System.out.println("Where do you want to put your card at?");
            int position = inputReader.nextInt();

            if (position < 1 || position > 20) {
                System.out.println("That spot doesn’t exist. Please enter a number between 1 and 20.");
                continue;
            }

            if (position > 16) {
                if (remaining > 0) {
                    remaining -= 1;
                    System.out.println("Discarded card. Discards remaining: " + remaining);
                    current = currentCard.singleCard();
                    continue;
                } else {
                    System.out.println("Invalid: discard pile is full.");
                    continue;
                }
            }
            boolean found = false;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 5; j++) {
                    if (state[i][j].equals(String.valueOf(position))) {
                        state[i][j] = current;
                        filled++;
                        System.out.println("Card placed at spot " + position + " (" + filled + "/16 filled)");
                        found = true;
                        current = currentCard.singleCard();
                        break;
                    }
                }
                if (found) {
                    break;
                }
            }
            if (!found) {
                System.out.println("That spot is already filled. Try again.");
            }
        }
        System.out.println("All 16 spots are filled! Game over.");
        return state;
    }

    public void showBoard() {
        for (int i = 0; i < state.length; i++) {
            for (int j = 0; j < state[i].length; j++) {
                System.out.printf("%-4s", this.state[i][j]);
            }
            System.out.println();
        }
    }

    public static void play(){
        Card myCard = new Card();
        myCard.singleCard();
        System.out.println(myCard.singleCard());
        BlackjackSolitaire  display = new  BlackjackSolitaire ();
        display.showBoard();
        display.changeState();
        display.showBoard();
        finalScores fs = new finalScores(display);
        int result = fs.finalScores();
    }
}








