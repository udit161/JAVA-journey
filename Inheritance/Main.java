public class Main {
    public static void main(String[] args) {
        // Inheritance = One class inherits the attriutes and methods from aother class.
        // child <- Pare<-- Grandparentnt

        Dogs dog = new Dogs();
        Cats cat = new Cats();

        System.out.println(dog.isAlive);
        System.out.println(cat.isAlive);

        dog.eat();
        cat.eat();

        System.out.println(dog.lives);
        System.out.println(cat.lives);

        dog.speak();
        cat.speak();

    }

}