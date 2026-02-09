export interface Card {
    wasLastAnswerIncorrect(): boolean;
}

export interface CardOrganizer {
    organize(cards: Card[]): void;
}