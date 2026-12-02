public class Varags {
    public static void main(String[] args) {
        // Varargs = allow a method to accept a varying # of arguements.
        // makes methods flexible, no need for overloaded methods
        // java will pack the arguements into an array
        // ...(ellipsis)

        System.out.println(add(1, 2, 3, 4));
    }

    static int add(int... numbers) {

        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

}
