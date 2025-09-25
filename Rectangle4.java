class Rectangleinfo
{
double length;
double breadth;
void rectangleInfo()
{
System.out.println("The length of the rectangle is" +length);
System.out.println("The breadth of the rectangle is "+breadth);
double area = length * breadth;
double perimeter = 2*(length+breadth);
System.out.println("The area of the rectangle is"+area);
System.out.println("The perimeter of the rectangle is"+perimeter);
System.out.println("--------------------------");
}
}
class Rectangle4
{
public static void main(String[] args)
{
Rectangleinfo r1 = new Rectangleinfo();
r1.length = 5;
r1.breadth = 2.5;
Rectangleinfo r2 = new Rectangleinfo();
r2.length = 10;
r2.breadth = 20;
Rectangleinfo r3 = new Rectangleinfo();
r3.length = 50;
r3.breadth = 200;
r1.rectangleInfo();
r2.rectangleInfo();
r3.rectangleInfo();

}
}