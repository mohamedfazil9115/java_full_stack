package OOPS.polmorphism;
import java.util.*;
// class shape{
//     void area(){
//         System.out.println("welcome");
//     }
// }
// class square extends shape{
//     void area(int side) {
//         int cal=side*side;
//         System.out.println("the area of the square is "+cal);
//     }
//     void area(Double radius){
//         Double calc=3.14*radius*radius;
//         System.out.println("the area of the circle is "+calc);
//     }
// }

// class circle extends shape{
    
// }
    

// public class area1 {
//     public static void main(String[] args) {
//         shape obj=new square();
//         obj.area();
//         obj.area(60);
//     }
    
// }
class Shape {
    void area(double value) {
        System.out.println("Not defined");
    }
}

class Square extends Shape {
    void area(double side) {
        System.out.println("Square area: " + (side * side));
    }
    void print(){
        System.out.println("hello");
    }
}

class Circle extends Shape {
    void area(double radius) {
        System.out.println("Circle area: " + (3.14 * radius * radius));
    }
}

public class area1 {
    public static void main(String[] args) {
        Shape obj = new Square();
        Scanner sc = new Scanner(System.in);
        obj = new Circle();
        obj.area(7);
        obj.area(45);
    }
}
