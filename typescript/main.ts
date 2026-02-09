import { Flashcard } from './Card';
import { newRecentMistakesFirstSorter } from './RecentMistakesFirstSorter';

const cards = [
    new Flashcard(false),
    new Flashcard(true),
    new Flashcard(false)
];

newRecentMistakesFirstSorter.organize(cards);

cards.forEach(card => {
    console.log(card.wasLastAnswerIncorrect() ? "Incorrect Card" : "Correct Card");
});