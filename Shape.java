import java.util.Scanner;
abstract class Shapes
{
int a,b;
abstract void Area();
}
class Rectangle extends Shapes
{
void Area()
{
System.out.println("Area of Rectangle:"+(a*b));
}
}
class Triangle extends Shapes
{
void Area()
{
System.out.println("Area of Triangle:"+(0.5*a*b));
}
}
class Circle extends Shapes
{
void Area()
{
System.out.println("Area of Circle:"+(3.14*a*a));
}
}
class Main
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
Rectangle rec=new Rectangle();
System.out.println("Enter length:");
rec.a=sc.nextInt();
System.out.println("Enter breadth:");

rec.b=sc.nextInt();
Triangle tri=new Triangle();
System.out.println("Enter base:");
tri.a=sc.nextInt();
System.out.println("Enter height:");
tri.b=sc.nextInt();
Circle cir=new Circle();
System.out.println("Enter radius:");
cir.a=sc.nextInt();
System.out.println();
rec.Area();
tri.Area();
cir.Area();
sc.close();
}
}





