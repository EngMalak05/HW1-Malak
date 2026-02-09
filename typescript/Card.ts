import { Card } from './CardOrganizer';

export class Flashcard implements Card {
    private isError: boolean;

    constructor(isError: boolean) {
        this.isError = isError;
    }

    wasLastAnswerIncorrect(): boolean {
        return this.isError;
    }
}