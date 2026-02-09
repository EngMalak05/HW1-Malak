public class Card {
    private boolean incorrect;

    public Card(boolean incorrect) {
        this.incorrect = incorrect;
    }

    public boolean wasLastAnswerIncorrect() {
        return incorrect;
    }
}