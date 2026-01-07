package ExceptioncollectionQ5;

import java.util.Stack;

public class StackOperations {

    // Create Stack
    Stack<Integer> stack = new Stack<>();

    // Method to push element into stack
    public void pushElement(int value) {
        stack.push(value);
        System.out.println(value + " pushed into stack");
    }

    // Method to pop element from stack
    public void popElement() {
        if (!stack.isEmpty()) {
            int removed = stack.pop();
            System.out.println(removed + " popped from stack");
        } else {
            System.out.println("Stack is empty. Cannot pop.");
        }
    }

    // Main method to test
    public static void main(String[] args) {
        StackOperations so = new StackOperations();

        so.pushElement(10);
        so.pushElement(20);
        so.pushElement(30);

        so.popElement();
        so.popElement();
        so.popElement();
        so.popElement();
    }
}
