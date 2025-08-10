



public class QuesesArray {

    public static void main(String[] args) {
        Queses q = new Queses(5);  // Example with maxSize of 5
        q.push(2);
        q.push(4);
        System.out.println("Top element: " + q.top());
        System.out.println("Queue size: " + q.size());
        System.out.println("Popped element: " + q.pop());
    }
}

class Queses {

    private int[] arr;
    private int start, end, currSize, maxSize;

    // Default constructor
    public Queses() {
        this(16); // Default size of 16
    }

    // Parameterized constructor
    public Queses(int maxSize) {
        this.maxSize = maxSize;
        arr = new int[maxSize];
        start = -1;
        end = -1;
        currSize = 0;
    }

    // Push method to add an element
    public void push(int x) {
        if (currSize == maxSize) {
            System.out.println("Queue is full");
            return;
        }

        if (end == -1) { // First element
            start = 0;
            end = 0;
        } else {
            end = (end + 1) % maxSize;
        }

        arr[end] = x;
        currSize++;
    }

    // Pop method to remove an element
    public int pop() {
        if (currSize == 0) {
            System.out.println("Queue is empty");
            return -1; // Indicating the queue is empty
        }

        int el = arr[start];
        if (start == end) { // Queue becomes empty
            start = end = -1;
        } else {
            start = (start + 1) % maxSize;
        }
        currSize--;
        return el;
    }

    // Peek at the front element
    public int top() {
        if (currSize == 0) {
            System.out.println("Queue is empty");
            return -1; // Indicating the queue is empty
        }
        return arr[start];
    }

    // Get current size of the queue
    public int size() {
        return currSize;
    }
}
