
public class Test3 {
   public static void main(String[] args) {
    Calculator c = new Calculator();
    System.out.println(c.add(6, 7));
    System.out.println(c.add(5, 6, 8));
    System.out.println(c.add("hello", "java"));
   }
}
   
  
  
class Calculator {
int add(int a,int b){
    return a+b;
}
int add(int a, int b, int c){
    return a+b+c;
}
String add(String a, String b){
    return a+b;
}
    
}

