public class TaskQueue {
    private int id;
    private String title;

    public TaskQueue(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }

    @Override
    public String toString() {
        return "Task #" + id + ": " + title;
    }
}