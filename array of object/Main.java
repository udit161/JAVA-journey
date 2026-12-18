public class Main {
    public static void main(String[] args) {

        Car[] cars = { new Car("mercedes", "Black"), new Car("mclaren", "beige") };

        for (Car car : cars) {
            car.color = "black";
        }
        for (Car car : cars) {
            car.drive();
        }

    }

}
