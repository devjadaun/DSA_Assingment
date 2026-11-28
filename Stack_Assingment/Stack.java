public class Stack {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node top;
    int count;

    void push(int data) {
        Node node = new Node(data);
        node.next = top;
        top = node;
        count++;
    }

    Integer pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return null;
        }

        int value = top.data;
        top = top.next;
        count--;
        return value;
    }

    Integer peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    boolean isEmpty() {
        return top == null;
    }

    int size() {
        return count;
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        Node current = top;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    static String reverseString(String text) {
        Stack stack = new Stack();
        for (int i = 0; i < text.length(); i++) {
            stack.push(text.charAt(i));
        }

        String answer = "";
        while (!stack.isEmpty()) {
            answer += (char) stack.pop().intValue();
        }
        return answer;
    }

    static boolean isPalindrome(String text) {
        Stack stack = new Stack();
        for (int i = 0; i < text.length(); i++) {
            stack.push(text.charAt(i));
        }

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    Stack reverseStack() {
        Stack answer = new Stack();
        Node current = top;
        while (current != null) {
            answer.push(current.data);
            current = current.next;
        }
        return answer;
    }

    Integer middle() {
        if (top == null) {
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
        System.out.println("Peek: " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        stack.display();
        System.out.println("Size: " + stack.size());
        System.out.println("Is Empty: " + stack.isEmpty());

        System.out.println("Reverse of hello: " + reverseString("hello"));
        System.out.println("Is level a palindrome: " + isPalindrome("level"));

        Stack reversed = stack.reverseStack();
        System.out.print("Reversed stack: ");
        reversed.display();
        System.out.println("Middle element: " + stack.middle());
    }
}
