import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Card> cards = new ArrayList<>();
        cards.add(new Card(false));
        cards.add(new Card(false));
        cards.add(new Card(true));

        RecentMistakesFirstSorter sorter = new RecentMistakesFirstSorter();
        sorter.organize(cards);

        for (Card c : cards) {
            System.out.println(c.wasLastAnswerIncorrect() ? "Incorrect Card" : "Correct Card");
        }
    }
}