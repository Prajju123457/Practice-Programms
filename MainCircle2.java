class Circle
{
final static double Pi = 3.143;
double radius;
Circle(double radius)
{
this.radius = radius;
}
void circleInfo()
{
System.out.println("The radius of the circle is "+radius);
System.out.println("The area of the circle is "+Pi*radius*radius);
System.out.println("The circumference of the circle is "+2*Pi*radius);
}
}
class MainCircle1
{
public static void main(String [] ar)
{
Circle c1 = new Circle(7.8);
Circle c2 = new Circle(3.9);
c1.circleInfo();
c2.circleInfo();
}
}