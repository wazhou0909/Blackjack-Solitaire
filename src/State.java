import java.util.ArrayList;
import java.util.Scanner;

public class State {
    public String[][] state = new String[4][5];
    public State() {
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
    public String[][] changeState() {
        Card currentCard = new Card();
        String current = currentCard .singleCard();
        while (true) {
            System.out.println("Where do you want to put your card at?");
            Scanner inputReader = new Scanner(System.in);
            int position = inputReader.nextInt();
            if (position < 1 || position > 20) {
                System.out.println("The spot that doesn’t exist. Pleases enter a number between 1 to 20");
                continue;
            }
            boolean found = false;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 5; j++) {
                    if (state[i][j].equals(String.valueOf(position))) {
                        state[i][j] = current;
                        System.out.println("Card placed at spot " + position);
                        found = true;
                        return state; // stop after pl

                    }
                }
            }
            if (!found) {
                System.out.println("Spot has already been filled.");
            }
        }
    }
}



