public class Test8 {
  public static void main(String[] args) {
    Vehicle v;
    v = new Vehicle();
    v.run();

    v = new Car();
    v.run();

    v= new Bike();
    v.run();

    v = new Bus();
    v.run();
  }  
}
class Vehicle{
    void run(){
        System.out.println("vehicle is running");
    }
}
class Car extends Vehicle{
  void run(){
    System.out.println("Car is running");
  }
}
class Bike extends Vehicle{
    void run(){
  System.out.println("Bike is running");
    }
}
class Bus extends Vehicle{
    void run(){
        System.out.println("Bus is running");
    }
}