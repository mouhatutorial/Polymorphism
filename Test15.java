class Shape{
    void calculateArea(){
        System.out.println("calculating area of Shape");
    }
}
class Circle extends Shape{
    double radius;
    Circle(double r){
        radius = r;
    }
void calculateArea(){
    double area = Math.PI*radius*radius;
    System.out.println("Area of Circle: "+ area);
}
}
class Rectangle extends Shape{
    double length,width;

    Rectangle(double l,double w){
        length = l;
        width = w;
    }
    void calculateArea(){
        double area = length * width;
        System.out.println("Area of Rectangle: " + area);
    }
}
class Triangle extends Shape{
    double base,height;

    Triangle(double b,double h){
        base = b;
        height = h;
    }
    void calculateArea(){
        double area = 0.5 * base *height;
        System.out.println("Area of Triangle: "+ area);
    }
}
public class Test15 {
    public static void main(String[] args) {
        Shape s;
        s= new Circle(5);
        s.calculateArea();

        s= new Rectangle(4, 6);
        s.calculateArea();

        s= new Triangle(1.4, 1.8);
        s.calculateArea();
    }
}
