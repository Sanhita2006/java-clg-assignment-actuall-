
interface Stack<T> {

    void push(T item);

    T pop();

    void display();
}

class GenericStack<T> implements Stack<T> {

    T arr[];
    int top;
    int size;

    @SuppressWarnings("unchecked")
    GenericStack(int size) {
        this.size = size;
        arr = (T[]) new Object[size];
        top = -1;
    }

    public void push(T item) {

        if (top == size - 1) {
            System.out.println("Stack Overflow!");
            return;
        }

        arr[++top] = item;
        System.out.println(item + " pushed.");
    }

    public T pop() {

        if (top == -1) {
            System.out.println("Stack Underflow!");
            return null;
        }

        return arr[top--];
    }

    public void display() {

        System.out.println("Stack Elements:");

        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}

public class GenericInterfaceDemo {

    public static void main(String[] args) {

        // Integer Stack
        Stack<Integer> s1 = new GenericStack<>(5);

        System.out.println("--- Integer Stack ---");

        s1.push(100);
        s1.push(200);
        s1.push(300);

        s1.display();

        System.out.println("Popped: " + s1.pop());

        // String Stack
        Stack<String> s2 = new GenericStack<>(5);

        System.out.println("\n--- String Stack ---");

        s2.push("Apple");
        s2.push("Mango");
        s2.push("Orange");

        s2.display();

        System.out.println("Popped: " + s2.pop());
    }
}
