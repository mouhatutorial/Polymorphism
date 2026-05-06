public class Test2 {
public static void main(String[] args) {
     Area a = new Area();
     System.out.println("Circle Area: " + a.area(5));
     System.out.println("Rectangle: " + a.area(4, 9));
     System.out.println("Triangle Area: " +a.area(1.4, 1.6));
}
}
class Area{
    double area(int radius){
    return Math.PI * radius * radius;
}

int area(int length , int width){
    return length * width;
}
double area(double base, double height){
    return 0.5 * base * height;
}
}
