package discussion;
import enums.DiscussionStatus;
import exceptions.InvalidDiscussionStateException;
import java.util.ArrayList;
import java.util.Objects;

public class Discussion {
    private DiscussionStatus status;
    private final ArrayList<String> notes;

    public Discussion() {
        this.status = DiscussionStatus.PLANNED;
        this.notes = new ArrayList<>();
    }

    public DiscussionStatus getStatus() {
        return status;
    }

    public ArrayList<String> getNotes() {
        return notes;
    }

    public void start() {
        if (status != DiscussionStatus.PLANNED) {
            throw new InvalidDiscussionStateException(status, "start");
        }
        status = DiscussionStatus.RUNNING;
        System.out.println("Обсуждение началось.");
    }

    public void addNote(String note) {
        if (status != DiscussionStatus.RUNNING) {
            throw new InvalidDiscussionStateException(status, "addNote");
        }
        notes.add(note);
        System.out.println("Заметка добавлена: " + note);
    }

    public void finish() {
        if (status != DiscussionStatus.RUNNING) {
            throw new InvalidDiscussionStateException(status, "finish");
        }
        status = DiscussionStatus.DONE;
        System.out.println("Обсуждение завершено.");
    }

    public int countNotesContaining(String keyword) {
        int count = 0;
        for (String n : notes) {
            if (n.toLowerCase().contains(keyword.toLowerCase())) count++;
        }
        return count;
    }

    @Override
    public String toString() {
        return "Discussion{status=" + status + ", notes=" + notes + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Discussion that)) return false;
        return status == that.status && Objects.equals(notes, that.notes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, notes);
    }
}
