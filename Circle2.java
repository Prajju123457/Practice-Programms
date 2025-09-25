import java.util.Scanner;
class Circle2
{
public static void main(String [] args)
{
System.out.println("Enter the radius");
Scanner kb = new Scanner(System.in);
double radius = kb.nextDouble();
double area = 3.143*radius*radius;
double circumference = 2*3.143*radius;
System.out.println("Area of the circle is"+area);
System.out.println("Circumference of the circle is "+circumference);


}

}