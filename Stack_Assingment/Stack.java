class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class Stack {
    private Node top;
    private int count;

    public void push(int data) {
        pushWithoutMessage(data);
        System.out.println(data + " inserted");
    }

    private void pushWithoutMessage(int data) {
        Node node = new Node(data);
        node.next = top;
        top = node;
        count++;
    }

    public Integer pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return null;
        }

        int data = top.data;
        top = top.next;
        count--;
        return data;
    }

    public Integer peek() {
        return isEmpty() ? null : top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return count;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        Node current = top;
        while (current != null) {
            System.out.print(current.data);
            current = current.next;
            if (current != null) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }

    public static String reverseString(String value) {
        Stack characters = new Stack();
        for (int index = 0; index < value.length(); index++) {
            characters.pushWithoutMessage(value.charAt(index));
        }

        StringBuilder reversed = new StringBuilder();
        while (!characters.isEmpty()) {
            reversed.append((char) characters.pop().intValue());
        }
        return reversed.toString();
    }

    public static boolean isPalindrome(String value) {
        Stack characters = new Stack();
        for (int index = 0; index < value.length(); index++) {
            characters.pushWithoutMessage(value.charAt(index));
        }

        for (int index = 0; index < value.length(); index++) {
            if (value.charAt(index) != characters.pop()) {
                return false;
            }
        }
        return true;
    }

    public Stack reversed() {
        Stack reversedStack = new Stack();
        Node current = top;
        while (current != null) {
            reversedStack.pushWithoutMessage(current.data);
            current = current.next;
        }
        return reversedStack;
    }

    public Integer middle() {
        if (isEmpty()) {
            return null;
        }

        Node slow = top;
        Node fast = top;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }

    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        System.out.println("peek(): " + stack.peek());
        System.out.println(stack.pop() + " removed");
        stack.display();
        System.out.println("size(): " + stack.size());
        System.out.println("isEmpty(): " + stack.isEmpty());
        System.out.println(stack.pop() + " removed");
        System.out.println(stack.pop() + " removed");
        System.out.println("isEmpty(): " + stack.isEmpty());
        stack.pop();

        System.out.println("Reverse string: " + reverseString("stack"));
        System.out.println("Is level a palindrome? " + isPalindrome("level"));

        Stack challengeStack = new Stack();
        challengeStack.push(1);
        challengeStack.push(2);
        challengeStack.push(3);
        System.out.print("Reversed stack: ");
        challengeStack.reversed().display();
        System.out.println("Middle element: " + challengeStack.middle());
    }
}
