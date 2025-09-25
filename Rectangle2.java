import java.util.Scanner;
class Rectangle2
{
public static void main(String[] args)
{
System.out.println("Enter the length of the rectangle");
System.out.println("Enter the breadthof the rectangle");
Scanner kb = new Scanner(System.in);
double length = kb.nextDouble();
double breadth = kb.nextDouble();
double area = length*breadth;
double perimeter = 2*(length+breadth);
System.out.println("Area is" +area);
System.out.println("Perimeter is"+perimeter);
}
}