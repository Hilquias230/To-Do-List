package main.java.com.hilquias.todolist.domain;

public class Task {
    private final String description;
    private boolean complete;

    public Task(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public boolean isComplete() {
        return complete;
    }

    public void completed() {
        this.complete = true;
    }
}
