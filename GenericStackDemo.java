
class Stack<T> {

    int top;
    int size;
    T arr[];

    @SuppressWarnings("unchecked")
    Stack(int size) {
        this.size = size;
        arr = (T[]) new Object[size];
        top = -1;
    }

    void push(T item) {
        if (top == size - 1) {
            System.out.println("Stack Overflow!");
            return;
        }

        arr[++top] = item;
        System.out.println(item + " pushed.");
    }

    T pop() {
        if (top == -1) {
            System.out.println("Stack Underflow!");
            return null;
        }

        return arr[top--];
    }

    void display() {
        System.out.println("Stack Elements:");

        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}

public class GenericStackDemo {

    public static void main(String[] args) {

        // Integer Stack
        Stack<Integer> s1 = new Stack<>(5);

        System.out.println("--- Integer Stack ---");

        s1.push(10);
        s1.push(20);
        s1.push(30);

        s1.display();

        System.out.println("Popped: " + s1.pop());

        // String Stack
        Stack<String> s2 = new Stack<>(5);

        System.out.println("\n--- String Stack ---");

        s2.push("Java");
        s2.push("Python");
        s2.push("C++");

        s2.display();

        System.out.println("Popped: " + s2.pop());
    }
}
