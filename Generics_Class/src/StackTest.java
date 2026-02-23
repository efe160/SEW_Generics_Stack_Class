/**
 * Test class for the generic Stack.
 */
public class StackTest {

    public static void main(String[] args) {

        // ===== Test 1: Integer Stack =====
        try {
            Stack<Integer> numberStack = new Stack<>(3);

            // Push elements
            numberStack.push(10);
            numberStack.push(20);
            numberStack.push(30);

            // Show list
            System.out.println("Number stack: " + numberStack.list());

            // Test peek
            System.out.println("Peek: " + numberStack.peek());

            // Test pop
            System.out.println("Pop: " + numberStack.pop());
            System.out.println("After pop: " + numberStack.list());

            // Cause StackFullException
            numberStack.push(40);
            numberStack.push(50); // should throw exception

        } catch (Exception e) {
            System.out.println("Number stack error: " + e.getMessage());
        }


        // ===== Test 2: String Stack =====
        try {
            Stack<String> textStack = new Stack<>(2);

            textStack.push("Hello");
            textStack.push("World");

            System.out.println("Text stack: " + textStack.list());

            System.out.println("Peek: " + textStack.peek());

            textStack.pop();
            textStack.pop();

            // Cause StackEmptyException
            textStack.pop();

        } catch (Exception e) {
            System.out.println("Text stack error: " + e.getMessage());
        }
    }
}