public class Test11 {
   public static void main(String[] args) {
    Person p = new Person("Mouha",23);
    p.display();

    System.out.println();

    Student s = new Student("Alice",20 , "CS",101);
    s.display();
   } 
}
class Person{
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    void display(){
        System.out.println("Name: " + name);
        System.out.println("Age: " +age);
    }
}
class Student extends Person{
    String Course;
    int rollNo;

Student(String name, int age, String Course, int rollNo){
   super(name, age);
   this.Course = Course;
   this.rollNo = rollNo;
}
void display(){
    super.display();
    System.out.println("Course:"+Course);
    System.out.println("RollNo: " + rollNo);
}
}