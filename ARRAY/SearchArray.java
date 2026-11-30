
import java.util.Scanner;

public class SearchArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] fruits = { "apple", "orange", "mango" };
        String target;
        boolean isFound = false;

        System.out.println("Enter a fruits name : ");
        target = scanner.nextLine();

        for (int i = 0; i < fruits.length; i++) {
            if (fruits[i].equals(target)) {
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }

        if (!isFound) {
            System.out.println("Element not found in an array");
        }

        scanner.close();

    }

}
