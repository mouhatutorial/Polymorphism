class Calculator{
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b,int c){
        return a+b+c;
    }
double add(double a,double b){
    return a+b;
}
}
public class Test1 {
  public static void main(String[] args) {
    Calculator c = new Calculator();
    System.out.println(c.add(7, 8));
    System.out.println(c.add(8, 10, 16));
    System.out.println(c.add(1.5, 1.8));
  }  

    
}