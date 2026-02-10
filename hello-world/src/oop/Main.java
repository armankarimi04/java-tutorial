package oop;

public class Main {
    public static void main(String[] args) {
        // create an object
        Person person = new Person("Mari", 20); // this will call Person's constructor
        person.greet();

        Person person2 = new Person("Alice", 30);
        person2.greet();
    }
}
