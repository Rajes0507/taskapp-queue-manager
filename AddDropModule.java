public class AddDropModule {
    private Queue taskQueue;
    private int taskCounter;

    public AddDropModule() {
        this.taskQueue = new Queue(); // Uses your custom Queue class
        this.taskCounter = 1;
    }

    // 1. ADD TASK (Enqueue)
    public boolean addTask(String title) {
        if (taskQueue.isFull()) {
            System.out.println("Cannot add task. Queue is full!");
            return false;
        }
        TaskQueue newTask = new TaskQueue(taskCounter++, title);
        taskQueue.enqueue(newTask);
        System.out.println("➕ Task Added: " + newTask);
        return true;
    }

    // 2. DROP TASK (Dequeue - Drops the oldest task at the front)
    public TaskQueue dropTask() {
        if (taskQueue.isEmpty()) {
            System.out.println("No tasks to drop!");
            return null;
        }
        TaskQueue dropped = (TaskQueue) taskQueue.dequeue();
        System.out.println("Task Dropped: " + dropped);
        return dropped;
    }

    // 3. VIEW CURRENT QUEUE
    public void displayQueue() {
        if (taskQueue.isEmpty()) {
            System.out.println("📋 Task Queue is empty.");
            return;
        }
        System.out.print("📋 Pending Tasks: ");
        taskQueue.print();
    }
}