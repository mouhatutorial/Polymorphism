public class Test7 {
  public static void main(String[] args) {
    Employee e = new Employee();
    System.out.println("Employee Salary : " + e.getSalary());

    e = new Manager();
    System.out.println("Manager Salary:  " +e.getSalary());
  }  
}
class Employee{
    double getSalary(){
        return 30000;
    }
}
class Manager extends Employee{
    double getSalary(){
        return 50000;
    }
}
