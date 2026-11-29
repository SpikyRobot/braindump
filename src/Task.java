import java.time.LocalDate;

public class Task {

    private int id;
    private String text;
    private LocalDate dateAdded;
    private boolean done;


    public Task(int id, String text, LocalDate dateAdded, boolean done) {
        this.id = id;
        this.text = text;
        this.dateAdded = dateAdded;
        this.done = done;
    }

    public int getId() {
        return this.id;
    }

    public String getText() {
        return this.text;
    }

    public LocalDate getDateAdded() {
        return this.dateAdded;
    }

    public boolean getDone() {
        return this.done;
    }

    public void markDone() {
        this.done = true;
    }


}