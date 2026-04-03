// Parent class
class Animal {
    // Method to be overridden
    void sound() {
        System.out.println("Animals make sounds.");
    }
}

// Subclass
class Dog extends Animal {
    // Overriding the sound() method
    @Override
    void sound() {
        System.out.println("Dogs bark.");
    }
}

// Another Subclass
class Cat extends Animal {
    // Overriding the sound() method
    @Override
    void sound() {
        System.out.println("Cats meow.");
    }
}

public class OverRidding{
    public static void main(String[] args) {
        // Create objects of parent and child classes
        Animal myAnimal = new Animal(); // Parent class object
        Animal myDog = new Dog(); // Polymorphism with Dog
        Animal myCat = new Cat(); // Polymorphism with Cat

        // Call the sound() method on each object
        myAnimal.sound(); // Calls parent class method
        myDog.sound();    // Calls Dog's overridden method
        myCat.sound();    // Calls Cat's overridden method
    }
}
