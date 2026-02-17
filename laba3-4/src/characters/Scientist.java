package characters;

import enums.AccuracyLevel;
import enums.Mood;
import objects.Book;

import java.util.Objects;
import java.util.Random;

public class Scientist extends Character {
    private final int tasteForFantasy; // 0..100
    private final Random random = new Random();

    public Scientist(String name, Mood mood, int tasteForFantasy) {
        super(name, mood);
        this.tasteForFantasy = tasteForFantasy;
    }

    public int getTasteForFantasy() {
        return tasteForFantasy;
    }

    public String review(Book book) {
        int basePraise = (book.getAccuracy() == AccuracyLevel.HIGH) ? 70 : 35;
        int fantasyBonus = tasteForFantasy / 5;
        int praiseChance = Math.min(90, basePraise + fantasyBonus);

        int roll = random.nextInt(100);
        if (roll < praiseChance) {
            mood = Mood.PLEASED;
            return "хвалит книгу за интересную мысль";
        } else {
            mood = Mood.IRRITATED;
            return "недоволен: научно не обоснована";
        }
    }

    @Override
    public void reactTo(Book book) {
        String result = review(book);
        System.out.println(name + " " + result + ".");
    }

    @Override
    public void act() {
        speak("Обсуждаю прочитанное с другими учёными.");
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + ", tasteForFantasy=" + tasteForFantasy + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Scientist scientist = (Scientist) o;
        return tasteForFantasy == scientist.tasteForFantasy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tasteForFantasy);
    }
}
