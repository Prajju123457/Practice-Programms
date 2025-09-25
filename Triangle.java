import java.util.Scanner;
class Triangle
{
public static void main(String[] args)
 {
 Scanner sc = new Scanner(System.in);
 double area =0;
 for(int i = 1 ;i<=3;i++)
  {
System.out.println("Enter the base and height") ;
int base = sc.nextInt();
int height = sc.nextInt();
area = area + areaOfTriangle(base,height);
}
System.out.println("Area of triangle is "+(area/3));


}
public static double areaOfTriangle(int base, int height)
{
double area = 0.5*base*height;
return area;
}
}