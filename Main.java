impart java.util.Scanner;
class Shape
{
   double area;
    double perimeter;

    public void display()
    {
        System.out.println("Area: " + this.area);
        System.out.println("Perimeter: " + this.perimeter);
    }

}

class TwoDimensionalShape extends Shape
{
   
}

class Circle extends TwoDimensionalShape
{
    double radius;

    Circle(double radius)
    {
        this.radius = radius;
        this.area = Math.PI * radius * radius;
        this.perimeter = 2 * Math.PI * radius;
    }
    public void display()
    {
        System.out.println("Circle:");
        this.display();
    }
}

class Square extends TwoDimensionalShape
{
    double side;

    Square(double side)
    {
        this.side = side;
        this.area = side * side;
        this.perimeter = 4 * side;
    }
    public void display()
    {
        System.out.println("Square:");
        this.display();
    }
}

class Triangle extends TwoDimensionalShape
{
    double base;
    double height;
    double sideA;
    double sideB;
    double sideC;

    Triangle(double base, double height, double sideA, double sideB, double sideC)
    {
        this.base = base;
        this.height = height;
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
        this.area = 0.5 * base * height;
        this.perimeter = sideA + sideB + sideC;
    }
    public void display()
    {
        System.out.println("Triangle:");
        this.display();
    }
}

class ThreeDimensionalShape extends Shape
{
   
}

class Sphere extends ThreeDimensionalShape
{
    double radius;
    double volume;

    Sphere(double radius)
    {
        this.radius = radius;
        this.area = 4 * Math.PI * radius * radius;
        this.volume = (4.0/3.0) * Math.PI * radius * radius * radius;
    }
    public void display()
    {
        System.out.println("Sphere:");
        this.display();
        System.out.println("Volume: " + this.volume);
    }
}

class Cube extends ThreeDimensionalShape
{
    double side;
    double volume;

    Cube(double side)
    {
        this.side = side;
        this.area = 6 * side * side;
        this.volume = side * side * side;
    }
    public void display()
    {
        System.out.println("Cube:");
        this.display();
        System.out.println("Volume: " + this.volume);
    }
}

class Tetrahedron extends ThreeDimensionalShape
{
    double edge;
    double volume;

    Tetrahedron(double edge)
    {
        this.edge = edge;
        this.area = Math.sqrt(3) * edge * edge;
        this.volume = (edge * edge * edge) / (6 * Math.sqrt(2));
    }
    public void display()
    {
        System.out.println("Tetrahedron:");
        this.display();
        System.out.println("Volume: " + this.volume);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out .println("1. Circle\n2. Square\n3. Triangle\n4. Sphere\n5. Cube\n6. Tetrahedron\n ");
        int choice;
        do {
        System.out.println("Enter your choice: ");
        choice = in.nextInt();

            if(choice==1){
                System.out.println("Enter radius: ");
                double r=in.nextDouble();
                Circle c=new Circle(r);
                c.display();
            }
            else if(choice==2){
                System.out.println("Enter side: ");
                double s=in.nextDouble();
                Square sq=new Square(s);
                sq.display();
            }
            else if(choice==3){
                System.out.println("Enter base, height, sideA, sideB, sideC: ");
                double b=in.nextDouble();
                double h=in.nextDouble();
                double a=in.nextDouble();
                double bb=in.nextDouble();
                double cc=in.nextDouble();
                Triangle t=new Triangle(b,h,a,bb,cc);
                t.display();
            }
            else if(choice==4){
                System.out.println("Enter radius: ");
                double r=in.nextDouble();
                Sphere sp=new Sphere(r);
                sp.display();
            }
            else if(choice==5){
                System.out.println("Enter side: ");
                double s=in.nextDouble();
                Cube cu=new Cube(s);
                cu.display();
            }
            else if(choice==6){
                System.out.println("Enter edge: ");
                double e=in.nextDouble();
                Tetrahedron te=new Tetrahedron(e);
                te.display();
            }

        } while (choice < 1 || choice > 6);
    }
}
