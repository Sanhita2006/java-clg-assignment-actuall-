
import java.util.Scanner;

interface Stack {
    void push(String item);
    String pop();
    String peek();
    boolean isEmpty();
    void display();
}

class StackGrow {
    static String[] grow(String arr[]) {
        String newArr[] = new String[arr.length * 2];

        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }

        return newArr;
    }
}

class StringStack implements Stack {
    String arr[];
    int top;

    StringStack(int size) {
        arr = new String[size];
        top = -1;
    }

    public void push(String item) {
        if (top == arr.length - 1) {
            arr = StackGrow.grow(arr);
        }

        arr[++top] = item;
        System.out.println("Visited: " + item);
    }

    public String pop() {
        if (isEmpty()) {
            System.out.println("No history available.");
            return null;
        }

        return arr[top--];
    }

    public String peek() {
        if (isEmpty())
            return null;

        return arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void display() {
        System.out.println("\nBrowsing History:");

        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}

public class StackDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StringStack history = new StringStack(2);

        int choice;

        do {
            System.out.println("\n1. Visit Website");
            System.out.println("2. Back");
            System.out.println("3. Current Website");
            System.out.println("4. Display History");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter website URL: ");
                    String url = sc.nextLine();
                    history.push(url);
                    break;

                case 2:
                    String previous = history.pop();

                    if (previous != null)
                        System.out.println("Back from: " + previous);

                    System.out.println("Current: " + history.peek());
                    break;

                case 3:
                    System.out.println("Current Website: " +
                                       history.peek());
                    break;

                case 4:
                    history.display();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
