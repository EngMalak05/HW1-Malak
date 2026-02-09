import { Card, CardOrganizer } from './CardOrganizer';

export const newRecentMistakesFirstSorter: CardOrganizer = {
    organize(cards: Card[]): void {
        cards.sort((a: Card, b: Card) => {
            const aWrong = a.wasLastAnswerIncorrect();
            const bWrong = b.wasLastAnswerIncorrect();

            if (aWrong && !bWrong) return -1;
            if (!aWrong && bWrong) return 1;

            return 0;
        });
    }
};