import java.util.Scanner;
class Circle
{
  public static double areaOfCircle(double r)
   {
     double area = 3.14*r*r; 
	return area;
   }
public static void main(String [] args)
{
Scanner sc =new Scanner(System.in);
double area = 0;
for(int i=1;i<=3;i++)
{
System.out.println("Enter the radius");
double r = sc.nextDouble();
area = area + areaOfCircle(r);
}
System.out.println("Area of the circle is" +(area/3));
}
}