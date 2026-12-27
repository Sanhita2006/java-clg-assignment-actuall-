
import java.util.Scanner;

class StringArray {
    String arr[];
    int n;

    void setLength(int n) {
        this.n = n;
        arr = new String[n];
    }

    void populate(Scanner sc) {
        System.out.println("Enter " + n + " strings:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }
    }

    void linearSearch(String key) {
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i].equalsIgnoreCase(key)) {
                System.out.println("String found at position " + (i + 1));
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("String not found.");
    }
}

public class StringSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StringArray obj = new StringArray();

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        sc.nextLine();

        obj.setLength(n);
        obj.populate(sc);

        System.out.print("Enter string to search: ");
        String key = sc.nextLine();

        obj.linearSearch(key);

        sc.close();
    }
}
