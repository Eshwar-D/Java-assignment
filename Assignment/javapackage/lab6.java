package javapackage;

abstract class shape{
    void calculateArea(){}
    void calculatePerimeter(){}
}
class circle{
    double radius;
    circle(double r){
        radius = r;
    }
    void calculateArea(){
        System.out.println("Area of circle = "+Math.PI*radius*radius);
    }
    void calculatePerimeter(){
        System.out.println("Circumference of circle = "+2*Math.PI*radius);
    }
}
class triangle{
    double a,b,c,s;
    triangle(double s1,double s2, double s3){
        a = s1;
        b = s2;
        c = s3;
    }
    void calculateArea(){
        s = (a+b+c)/2;
        System.out.println("Area of triangle = "+Math.sqrt(s*(s-a)*(s-b)*(s-c)));
    }
    void calculatePerimeter(){
        System.out.println("Perimeter of triangle = "+(a+b+c));
    }
}

public class lab6 {
    public static void main(String args[]){
        circle c = new circle(5);
        triangle t = new triangle(3,4,5);
        c.calculateArea();
        c.calculatePerimeter();
        t.calculateArea();
        t.calculatePerimeter();
    }
}
