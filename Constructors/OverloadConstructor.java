public class OverloadConstructor {
    int id;
    String name;

    // Constructor with no parameter
    OverloadConstructor() {
        id = 0;
        name = "Default Name";
    }

    // Constructor with one parameter
    OverloadConstructor(int id) {
        this.id = id;
        name = "Default Name";
    }

    // Constructor with two parameters
    OverloadConstructor(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

    public static void main(String[] args) {
        OverloadConstructor obj1 = new OverloadConstructor();
        OverloadConstructor obj2 = new OverloadConstructor(1);
        OverloadConstructor obj3 = new OverloadConstructor(2, "John Doe");

        obj1.display();
        obj2.display();
        obj3.display();
    }
}