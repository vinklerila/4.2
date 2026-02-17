package characters;

import discussion.Discussion;
import enums.AccuracyLevel;
import enums.Mood;
import objects.Book;
import objects.Invitation;

import java.util.Objects;

public class Znayka extends Character {
    private int confidence;
    private int reputation;

    public Znayka(String name, Mood mood, int confidence, int reputation) {
        super(name, mood);
        this.confidence = confidence;
        this.reputation = reputation;
    }

    public int getConfidence() {
        return confidence;
    }

    public int getReputation() {
        return reputation;
    }

    public Book writeBook(String title, AccuracyLevel accuracy) {
        speak("Я написал книгу \"" + title + "\"!");
        confidence += 1;
        return new Book(title, accuracy, 0);
    }

    public void arrive(Invitation invitation) {
        speak("Я приехал по приглашению от \"" + invitation.from() + "\". Тема: " + invitation.topic());
        mood = Mood.CALM;
    }

    public void defend(Book book, Discussion discussion) {
        speak("Я защищаю свою книгу \"" + book.getTitle() + "\"!");

        int praise = discussion.countNotesContaining("похвала");
        int critique = discussion.countNotesContaining("критика");

        if (praise > critique) {
            reputation += 1;
            mood = Mood.PLEASED;
            System.out.println("Репутация Знайки выросла. Теперь: " + reputation);
        } else if (critique > praise) {
            reputation -= 1;
            mood = Mood.IRRITATED;
            System.out.println("Репутация Знайки упала. Теперь: " + reputation);
        } else {
            mood = Mood.CALM;
            System.out.println("Репутация Знайки не изменилась. Теперь: " + reputation);
        }
    }

    @Override
    public void reactTo(Book book) {
        // Знайка обычно доволен своим трудом.
        mood = Mood.PLEASED;
        speak("Я уверен, что книга отличная!");
    }

    @Override
    public void act() {
        speak("Готов отвечать на вопросы академиков.");
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") +
                ", confidence=" + confidence +
                ", reputation=" + reputation + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Znayka znayka = (Znayka) o;
        return confidence == znayka.confidence && reputation == znayka.reputation;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), confidence, reputation);
    }
}
