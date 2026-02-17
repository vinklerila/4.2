package characters;

import discussion.Discussion;
import enums.AccuracyLevel;
import enums.Mood;
import interfaces.Speaker;
import objects.Book;
import org.Academy;

import java.util.Objects;

public class ProfZvezdochkin extends Character implements Speaker {
    private final int strictness;

    public ProfZvezdochkin(String name, Mood mood, int strictness) {
        super(name, mood);
        this.strictness = strictness;
    }

    public int getStrictness() {
        return strictness;
    }

    public void critique(Book book) {
        if (book.getAccuracy() == AccuracyLevel.LOW) {
            mood = Mood.ANGRY;
            speak("Это не книга, а какая-то чертова чепуха! Где научное обоснование?");
        } else {
            mood = Mood.IRRITATED;
            speak("В целом неплохо… но требуется больше точности и порядка.");
        }
    }

    public void proposeDiscussion(Academy academy, Book book) {
        speak("Предлагаю обсудить эту книгу и разобрать её по косточкам!");
        academy.agreeToDiscuss(book);
    }

    @Override
    public void makeReport(Discussion discussion, Book book) {
        speak("Я сделаю доклад по книге \"" + book.getTitle() + "\".");

        if (book.getAccuracy() == AccuracyLevel.LOW) {
            discussion.addNote("критика: научно не обоснована");
            discussion.addNote("критика: слишком много фантазий, мало точности");
            if (strictness >= 7) {
                discussion.addNote("критика: нарушение порядка и логики");
            }
        } else {
            discussion.addNote("похвала: есть стремление к точности");
            discussion.addNote("похвала: идея интересная и аккуратно изложена");
            if (strictness >= 7) {
                discussion.addNote("критика: можно усилить доказательность");
            }
        }
    }

    @Override
    public void reactTo(Book book) {
        critique(book);
    }

    @Override
    public void act() {
        speak("Готовлюсь к докладу.");
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + ", strictness=" + strictness + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        ProfZvezdochkin that = (ProfZvezdochkin) o;
        return strictness == that.strictness;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), strictness);
    }
}
