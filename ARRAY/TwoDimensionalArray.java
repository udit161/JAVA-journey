public class TwoDimensionalArray {
    public static void main(String[] args) {
        // 2d = An array where each element is an array Useful for sorting a matrix of
        // data.

        String[] fruits = { "apple", "orange", "banana" };
        String[] vegetables = { "potato", "onion", "carrot" };
        String[] iceCreamv = { "chocolate", "vanilla", "cookiesNcream" };

        String[][] groceries = { fruits, vegetables, iceCreamv };
        groceries[0][1] = "Pineapple";
        for (String[] foods : groceries) {
            for (String food : foods) {
                System.out.print(food + " ");

            }
            System.out.println();

        }

    }

}
