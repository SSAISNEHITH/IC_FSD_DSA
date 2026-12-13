import java.util.NoSuchElementException;
import java.util.Stack;

public class s8q7 {
    static class MyQueue {
        private final Stack<Integer> inStack = new Stack<>();
        private final Stack<Integer> outStack = new Stack<>();

        public void enqueue(int x) {
            inStack.push(x);
        }

        public int dequeue() {
            if (isEmpty()) {
                throw new NoSuchElementException("Queue is empty");
            }
            shiftStacks();
            return outStack.pop();
        }

        public int peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Queue is empty");
            }
            shiftStacks();
            return outStack.peek();
        }

        public boolean isEmpty() {
            return inStack.isEmpty() && outStack.isEmpty();
        }

        private void shiftStacks() {
            if (outStack.isEmpty()) {
                while (!inStack.isEmpty()) {
                    outStack.push(inStack.pop());
                }
            }
        }
    }

    public static void main(String[] args) {
        // Example 1
        MyQueue q1 = new MyQueue();
        q1.enqueue(10);
        q1.enqueue(20);
        q1.enqueue(30);
        System.out.println("Dequeued = " + q1.dequeue());
        System.out.println("Front = " + q1.peek());

        // Example 2
        MyQueue q2 = new MyQueue();
        q2.enqueue(5);
        q2.enqueue(15);
        System.out.println("Dequeued = " + q2.dequeue());
        System.out.println("Dequeued = " + q2.dequeue());
        System.out.println(q2.isEmpty());
    }
}
