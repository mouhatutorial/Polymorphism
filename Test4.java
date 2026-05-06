public class Test4 {

    public static void main(String[] args) {
    Shape s;
      s = new Shape();
       s.draw();

       s = new Circle();
       s.draw(); 

       s = new Square();
       s.draw();
   } 
}

class Shape{
    void draw(){
        System.out.println("Drawing Shape");
}
}
class Circle extends Shape{
    void draw(){
        System.out.println("Drawing Circle");
    }
}
class Square extends Shape{
    void draw(){
        System.out.println("Drawing Square");
    }
}