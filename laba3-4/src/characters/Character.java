package characters;

import enums.Mood;
import objects.Book;

import java.util.Objects;

public abstract class Character {
    protected final String name;
    protected Mood mood;

    protected Character(String name, Mood mood) {
        this.name = name;
        this.mood = mood;
    }

    public String getName() {
        return name;
    }

    public Mood getMood() {
        return mood;
    }

    public void speak(String text) {
        System.out.println(name + ": " + text);
    }

    public void read(Book book) {
        System.out.println(name + " читает книгу \"" + book.getTitle() + "\"...");
        reactTo(book);
    }

    public abstract void act();               // абстрактный метод (требование)
    public abstract void reactTo(Book book);  // удобно для полиморфизма

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', mood=" + mood + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Character character = (Character) o;
        return Objects.equals(name, character.name) && mood == character.mood;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name, mood);
    }
}
