import java.util.Collections;

public class Card {
    public String card;
    Deck deck = new Deck();
    public void shuffleCard() {
        Collections.shuffle(deck.cards);
    }

    public String singleCard(){
        this.card = deck.cards.remove(0);
        return this.card ;
    }
}
