public class Queue {
    int[] a;
    int front;
    int rear;
    int max;

    Queue(int size) {
        max = size;
        a = new int[max];
        front = rear = -1;
    }

    void enQueue(int element) {
        if (front == (rear + 1) % max) {
            System.out.println("Overflow");
            return;
        }

        if (front == -1) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % max;
        }

        a[rear] = element;
    }

    void deQueue() {
        if (front == -1) {
            System.out.println("Underflow");
            return;
        }

        System.out.println("Deleted Element: " + a[front]);
        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % max;
        }
    }

    int frontElement() {
        if (front == -1) {
            System.out.println("Underflow");
            return -1;
        }
        return a[front];
    }

    int rearElement() {
        if (rear == -1) {
            System.out.println("Underflow");
            return -1;
        }
        return a[rear];
    }

    void display() {
        if (front == -1) {
            System.out.println("Underflow");
            return;
        }

        System.out.print("Queue: ");
        int i = front;
        while (true) {
            System.out.print(a[i] + " ");
            if (i == rear) {
                break;
            }
            i = (i + 1) % max;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Queue q1 = new Queue(5);
        q1.enQueue(10);
        q1.enQueue(20);
        q1.enQueue(30);
        q1.enQueue(40);
        q1.enQueue(50);
        q1.display();

        Queue q2 = new Queue(5);
        q2.enQueue(10);
        q2.enQueue(20);
        q2.enQueue(30);
        q2.enQueue(40);
        q2.enQueue(50);
        q2.deQueue();
        q2.display();

        Queue q3 = new Queue(5);
        q3.enQueue(15);
        q3.enQueue(25);
        q3.enQueue(35);
        q3.enQueue(45);
        q3.enQueue(55);
        System.out.println("Front Element: " + q3.frontElement());

        Queue q4 = new Queue(5);
        q4.enQueue(5);
        q4.enQueue(10);
        q4.enQueue(15);
        q4.enQueue(20);
        q4.enQueue(25);
        System.out.println("Rear Element: " + q4.rearElement());

        Queue q5 = new Queue(5);
        q5.enQueue(10);
        q5.enQueue(20);
        q5.enQueue(30);
        q5.deQueue();
        q5.enQueue(40);
        q5.enQueue(50);
        q5.display();
        System.out.println("Front: " + q5.frontElement());
        System.out.println("Rear: " + q5.rearElement());
    }
}
