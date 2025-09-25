class Circleinfo
{
double r;
double pi = 3.14;
void circleInfo()
{
System.out.println("The radius of the circle is"+r);
double area = pi*r*r;
System.out.println("The area of the circle is"+area);
double circumference = 2*pi*r;
System.out.println("The circumference of the circle is"+circumference);
System.out.println("------------------------------");
}
}
class Circle4
{
public static void main(String[] args)
{
Circleinfo c1 = new Circleinfo();
c1.r = 5.6;
Circleinfo c2 = new Circleinfo();
c2.r=5;
Circleinfo c3 = new Circleinfo();
c3.r=10;
c1.circleinfo();
c2.circleinfo();
c3.circleinfo();
}
}