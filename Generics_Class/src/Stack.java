/**
 * Generic Stack implementation using an array.
 * Implements the LIFO (Last In, First Out) principle.
 *
 * @param <T> The type of elements stored in the stack
 */
public class Stack<T> {

    private Object[] elements;   // internal array (cannot create T[])
    private int top;             // index of next free position
    private int capacity;

    /**
     * Default constructor with capacity 10.
     */
    public Stack() {
        this.capacity = 10;
        this.elements = new Object[capacity];
        this.top = 0;
    }

    /**
     * Constructor with custom capacity.
     *
     * @param capacity maximum number of elements
     */
    public Stack(int capacity) {
        this.capacity = capacity;
        this.elements = new Object[capacity];
        this.top = 0;
    }

    /**
     * Pushes an element onto the stack.
     *
     * @param item element to push
     * @throws StackFullException if stack is full
     */
    public void push(T item) throws StackFullException {
        if (top == capacity) {
            throw new StackFullException("Stack is full.");
        }
        elements[top++] = item;
    }

    /**
     * Removes and returns the top element.
     *
     * @return top element
     * @throws StackEmptyException if stack is empty
     */
    public T pop() throws StackEmptyException {
        if (top == 0) {
            throw new StackEmptyException("Stack is empty.");
        }
        T item = (T) elements[--top]; // cast required
        elements[top] = null; // avoid memory leak
        return item;
    }

    /**
     * Returns the top element without removing it.
     *
     * @return top element
     * @throws StackEmptyException if stack is empty
     */
    public T peek() throws StackEmptyException {
        if (top == 0) {
            throw new StackEmptyException("Stack is empty.");
        }
        return (T) elements[top - 1]; // cast required
    }

    /**
     * Returns all stack elements separated by ";".
     *
     * @return concatenated string of elements
     */
    public String list() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < top; i++) {
            result.append(elements[i]);
            if (i < top - 1) {
                result.append(";");
            }
        }
        return result.toString();
    }
}
