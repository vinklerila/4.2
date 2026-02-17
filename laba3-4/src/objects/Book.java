package objects;

import enums.AccuracyLevel;

import java.util.Objects;

public class Book {
    private final String title;
    private AccuracyLevel accuracy;
    private int popularity;

    public Book(String title, AccuracyLevel accuracy, int popularity) {
        this.title = title;
        this.accuracy = accuracy;
        this.popularity = popularity;
    }

    public String getTitle() {
        return title;
    }

    public AccuracyLevel getAccuracy() {
        return accuracy;
    }

    public int getPopularity() {
        return popularity;
    }

    public void setAccuracy(AccuracyLevel accuracy) {
        this.accuracy = accuracy;
        System.out.println("Научность книги теперь: " + accuracy);
    }

    public void increasePopularity(int delta) {
        if (delta <= 0) return;
        popularity += delta;
        System.out.println("Популярность книги \"" + title + "\" выросла на " + delta + ". Теперь: " + popularity);
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', accuracy=" + accuracy + ", popularity=" + popularity + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return Objects.equals(title, book.title) && accuracy == book.accuracy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, accuracy);
    }
}
