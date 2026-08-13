abstract class Shapes {

    abstract double Area();
    abstract double Perimeter();

    public void display(){
        System.out.println(" Area of " + getClass() + " is " + Area() + " And Perimeter is " + Perimeter());
    }
}
interface Drawable {
    void draw();
}

class Rectangle extends Shapes implements Drawable {
    double length, breadth;

    public Rectangle (double length, double breadth) {
        setLength(length);
        setBreadth(breadth);
    }

    public double getLength() { return length; }
    public void setLength(double length) { this.length = length; }
    public double getBreadth() { return breadth; } 
    public void setBreadth(double breadth) { this.breadth = breadth; }

    @Override
    public double Area(){
        double area = length * breadth;
        return area;
    }
    @Override
    public double Perimeter(){
        double perimeter = 2 * (length * breadth);
        return perimeter;
    }
    @Override
    public void draw (){
        super.display();
        System.out.println(" Rectangle is Created");
    }
}

class Triangle extends Shapes implements Drawable{
    double side1, side2, side3;

    public Triangle (double side1, double side2, double side3) {
        setSide1(side1);
        setSide2(side2);
        setSide3(side3);
    }

    public double getSide1() { return side1; }
    public void setSide1(double side1) { this.side1 = side1; }
    public double getSide2() { return side2; }
    public void setSide2(double side2) { this.side2 = side2; }
    public double getSide3() { return side3; } 
    public void setSide3(double side3) { this.side3 = side3; }

    @Override
    public double Perimeter(){
        double perimeter = side1 + side2 + side3;
        return perimeter;
    }
    @Override
    public double Area(){
        double area = (side1 * side2)/2;
        return area;
    }
    @Override
    public void draw() {
        super.display();
        System.out.println(" Triangle is Created");
    }
}

class Circle extends Shapes implements Drawable {
    double radius;

    public Circle (double radius) {
        setRadius(radius);
    }

    public double getRadius() { return radius; } 
    public void setRadius(double radius) { this.radius = radius; }

    @Override
    public double Perimeter(){ 
        double perimeter = 2 * Math.PI * radius;
        return perimeter;
    }
    @Override
    public double Area(){
        double area = Math.PI * radius * radius;
        return area;
    }
    @Override
    public void draw() {
        super.display();
        System.out.println(" Circle is Created");
    }
}

/**
 * ShapeCal
 */
public class ShapeCal {
    public static void main(String[] args) { System.out.println();

        Rectangle r1 = new Rectangle(12, 12);
        r1.draw(); System.out.println();

        Triangle t1 = new Triangle(12, 12, 12);
        t1.draw(); System.out.println();

        Circle c1 = new Circle(12);
        c1.draw(); System.out.println();

        Rectangle R1 = new Rectangle(0,0);
        R1.setLength(10); R1.setBreadth(20);
        R1.draw(); System.out.println();

        Circle C1 = new Circle(0);
        C1.setRadius(10);
        C1.draw(); System.out.println();

        Triangle T1 = new Triangle(0,0,0);
        T1.setSide1(12);T1.setSide2(13); T1.setSide3(14);
        T1.draw(); System.out.println();

    }
}