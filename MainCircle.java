class Circle
{
final static float PI = 3.143F;
double radius;

Circle(double r)
{
radius = r;
}

void dispInfo()
{
System.out.println("The radius of the circle is"+radius);
System.out.println("The area of the circle is"+(PI*radius*radius));
System.out.println("The circumference of the circle is"+(2*PI*radius));
}
}
class MainCircle
{
public static void main(String[] args)
{
Circle c1 = new Circle(203.22);
Circle c2 = new Circle(23.22);
c1.dispInfo();
System.out.println("------------------");
c2.dispInfo();
}
}