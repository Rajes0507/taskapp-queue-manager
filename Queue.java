public class Queue {
    private long cap = 10;
    private int size;
    private int idx_front;
    private int idx_back;
    private Object data[];

    // Constructor
    public Queue() {
        this.cap = 10;
        this.size = 0;
        this.idx_front = 0;
        this.idx_back = (int) this.cap - 1;
        this.data = new Object[(int) this.cap];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == cap;
    }

    public int size() {
        return size;
    }

    // ENQUEUE Operation
    public boolean enqueue(Object x) {
        if (isFull()) {
            throw new IllegalArgumentException("ERROR: Queue overflow, Queue is full");
        } else {
            idx_back = (idx_back + 1) % (int) cap;
            data[idx_back] = x;
            size++;
            return true;
        }
    }

    // DEQUEUE Operation
    public Object dequeue() {
        if (isEmpty()) {
            throw new IllegalArgumentException("ERROR: Queue underflow, Queue is empty");
        }
        Object item = data[idx_front];
        idx_front = (idx_front + 1) % (int) cap;
        size--;
        return item;
    }

    public Object front() {
        if (isEmpty()) {
            throw new IllegalArgumentException("ERROR: Queue underflow, Queue is empty");
        }
        return data[idx_front];
    }

    public Object back() {
        if (isEmpty()) {
            throw new IllegalArgumentException("ERROR: Queue underflow, Queue is empty");
        }
        return data[idx_back];
    }

    // TRAVERSAL / PRINT Operation
    public void print() {
        System.out.print("[FRONT] ");
        for (int i = idx_front, j = 0; j < size(); i++, j++) {
            System.out.print(data[i % (int) cap] + ", ");
        }
        System.out.print("[BACK]");
        System.out.println();
    }
}