class Rectangle
{
double length;
double breadth;

  Rectangle(double l , double b)
{
length = l;
breadth = b;
}
	void displayInfo()
	 {
		System.out.println("The length of the rectangle is "+length);
		System.out.println("The breadth of the rectangle is "+breadth);
		System.out.println("The area of the rectangle is "+(length*breadth));
		System.out.println("The perimeter of the rectangle is "+(2*(length+breadth)));
	 }
}
class MainRectangle
{
public static void main(String[] r)
{
Rectangle r1 = new Rectangle(10.2,20.2);
Rectangle r2 = new Rectangle(50.3,203.2);
r1.displayInfo();
System.out.println("-------------------------");
r2.displayInfo();
}
}