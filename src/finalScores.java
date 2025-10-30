public class finalScores {

    BlackjackSolitaire  state = new  BlackjackSolitaire ();
    public finalScores(BlackjackSolitaire s) {
        this.state = s;
    }

    public int cardValue(String card) {
        if (card == null || card.trim().equals("") || card.trim().equals(" ")) return 0;
        String t = card.trim().toUpperCase();
        if (t.length() > 1 && Character.isLetter(t.charAt(t.length() - 1))) {
            t = t.substring(0, t.length() - 1);
        }

        switch (t) {
            case "J":
            case "Q":
            case "K":
                return 10;
            case "A":
                return 11; // handle ace later
            default:
                try {
                    return Integer.parseInt(t);
                } catch (NumberFormatException e) {
                    return 0;
                }
        }
    }

    public int handSum(String[] cards) {
        int sum = 0;
        int aceCount = 0;

        for (String c : cards) {
            int v = cardValue(c);
            if (c != null && c.trim().toUpperCase().startsWith("A")) aceCount++;
            sum += v;
        }
        while (sum > 21 && aceCount > 0) {
            sum -= 10;
            aceCount--;
        }
        return sum;
    }

    public int scoreFromTable(int sum, int numCards) {
        if (sum > 21) return 0;
        if (sum == 21 && numCards == 2) return 10;
        if (sum == 21) return 7;
        if (sum == 20) return 5;
        if (sum == 19) return 4;
        if (sum == 18) return 3;
        if (sum == 17) return 2;
        return 1;
    }

    public int finalScores() {
        String[][] r = state.displayState();
        String[] row0 = {r[0][0], r[0][1], r[0][2], r[0][3], r[0][4]};
        String[] row1 = {r[1][0], r[1][1], r[1][2], r[1][3], r[1][4]};
        String[] row2 = {r[2][1], r[2][2], r[2][3]};
        String[] row3 = {r[3][1], r[3][2], r[3][3]};
        String[] col0 = {r[0][0], r[1][0]};
        String[] col1 = {r[0][1], r[1][1], r[2][1], r[3][1]};
        String[] col2 = {r[0][2], r[1][2], r[2][2], r[3][2]};
        String[] col3 = {r[0][3], r[1][3], r[2][3], r[3][3]};
        String[] col4 = {r[0][4], r[1][4]};

        // calculate all hand sums
        int[] allSums = {
                handSum(row0), handSum(row1), handSum(row2), handSum(row3),
                handSum(col0), handSum(col1), handSum(col2), handSum(col3), handSum(col4)
        };

        // number of cards in each hand (ignoring blanks)
        int[] cardCounts = {
                row0.length, row1.length, row2.length, row3.length,
                col0.length, col1.length, col2.length, col3.length, col4.length
        };

        int totalPoints = 0;
        for (int i = 0; i < allSums.length; i++) {
            totalPoints += scoreFromTable(allSums[i], cardCounts[i]);
        }

        System.out.println("Row sums: " + allSums[0] + ", " + allSums[1] + ", " + allSums[2] + ", " + allSums[3]);
        System.out.println("Col sums: " + allSums[4] + ", " + allSums[5] + ", " + allSums[6] + ", " + allSums[7] + ", " + allSums[8]);
        System.out.println("Total points = " + totalPoints);

        return totalPoints;
    }

}
