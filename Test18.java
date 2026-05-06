class Parent {

    // Static method (will be hidden, not overridden)
    static void show() {
        System.out.println("Static method in Parent");
    }

    // Instance method (can be overridden)
    void display() {
        System.out.println("Instance method in Parent");
    }
}

// Child class
class Child extends Parent {

    // Method hiding (static)
    static void show() {
        System.out.println("Static method in Child");
    }

    // Method overriding (instance)
    void display() {
        System.out.println("Instance method in Child");
    }
}

// Main class
public class Test18 {
    public static void main(String[] args) {

        Parent obj = new Child();  // Upcasting

        // Static method call (method hiding)
        obj.show();     // Decided by reference type (Parent)

        // Instance method call (method overriding)
        obj.display();  // Decided by object type (Child)
    }
}