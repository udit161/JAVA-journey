public class Main {

    public static void main(String[] args) {
        // super = Refers to the parent class (subclass <- superclass)
        // Used in contuctors and method overriding
        // calls the parent constructor to initialize attributes

        Person person = new Person("Tom", "Riddle");
        Student student = new Student("Harry", "Potter", 7.2);

        System.out.println(student.gpa);

        person.showName();
        student.showName();

        student.showGPA();
    }

}
