public class Test5 {
  public static void main(String[] args) {
    PrintData p = new PrintData();
    p.print(10);
    p.print("java");
    p.print(5.5);
  }  
}
class PrintData{
    void print(int x){
        System.out.println(x);
    }
    void print(String s){
        System.out.println(s);
    }
    void print(double d){
        System.out.println(d);
    }
}
