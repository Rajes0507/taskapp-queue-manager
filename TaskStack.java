import java.util.Stack;

public class TaskStack {

    private Stack<TaskView.Task> recentlyViewed;

    public TaskStack() {
        recentlyViewed = new Stack<>();
    }

    // Push newest viewed task
    public void push(TaskView.Task task) {

        recentlyViewed.remove(task);

        recentlyViewed.push(task);

    }

    // Remove latest task
    public TaskView.Task pop() {

        if (recentlyViewed.isEmpty())
            return null;

        return recentlyViewed.pop();

    }

    // View latest task
    public TaskView.Task peek() {

        if (recentlyViewed.isEmpty())
            return null;

        return recentlyViewed.peek();

    }

    // Return entire stack
    public Stack<TaskView.Task> getStack() {
        return recentlyViewed;
    }

    public boolean isEmpty() {
        return recentlyViewed.isEmpty();
    }

    public int size() {
        return recentlyViewed.size();
    }

    public void clear() {
        recentlyViewed.clear();
    }

}