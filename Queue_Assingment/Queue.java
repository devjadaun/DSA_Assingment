public class Queue {
    private final int[] elements;
    private int front;
    private int rear;
    private int count;

    public Queue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Queue capacity must be positive");
        }
        elements = new int[capacity];
        front = 0;
        rear = -1;
        count = 0;
    }

    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue Overflow");
            return;
        }
        rear = (rear + 1) % elements.length;
        elements[rear] = value;
        count++;
    }

    public Integer dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow");
            return null;
        }
        int value = elements[front];
        front = (front + 1) % elements.length;
        count--;
        if (count == 0) {
            front = 0;
            rear = -1;
        }
        return value;
    }

    public Integer peekFront() {
        return isEmpty() ? null : elements[front];
    }

    public Integer peekRear() {
        return isEmpty() ? null : elements[rear];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == elements.length;
    }

    public int size() {
        return count;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue: ");
        for (int index = 0; index < count; index++) {
            System.out.print(elements[(front + index) % elements.length]);
            if (index < count - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Queue enqueueExample = new Queue(5);
        int[] firstValues = {10, 20, 30, 40, 50};
        for (int value : firstValues) {
            enqueueExample.enqueue(value);
        }
        enqueueExample.display();

        Queue dequeueExample = new Queue(5);
        for (int value : firstValues) {
            dequeueExample.enqueue(value);
        }
        System.out.println("Deleted Element: " + dequeueExample.dequeue());
        dequeueExample.display();

        Queue frontExample = new Queue(5);
        int[] secondValues = {15, 25, 35, 45, 55};
        for (int value : secondValues) {
            frontExample.enqueue(value);
        }
        System.out.println("Front Element: " + frontExample.peekFront());

        Queue rearExample = new Queue(5);
        int[] thirdValues = {5, 10, 15, 20, 25};
        for (int value : thirdValues) {
            rearExample.enqueue(value);
        }
        System.out.println("Rear Element: " + rearExample.peekRear());

        Queue operationsExample = new Queue(5);
        operationsExample.enqueue(10);
        operationsExample.enqueue(20);
        operationsExample.enqueue(30);
        System.out.println("Deleted Element: " + operationsExample.dequeue());
        operationsExample.enqueue(40);
        operationsExample.enqueue(50);
        operationsExample.display();
        System.out.println("Front: " + operationsExample.peekFront());
        System.out.println("Rear: " + operationsExample.peekRear());
    }
}
