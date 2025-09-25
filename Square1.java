class SquareInfo
{
double side;
void squareInfo()
{
System.out.println("The side of the square is"+side);
double area = side*side;
System.out.println("The area of the square is"+area);
double perimeter = 4*side;
System.out.println("The perimeter of the square is"+perimeter);
System.out.println("--------------------------------------");
}
}
class Square1
{
public static void main(String [] args)
{
SquareInfo s1 = new SquareInfo();
s1.side = 5;
SquareInfo s2 = new SquareInfo();
s2.side = 10;
SquareInfo s3 = new SquareInfo();
s3.side = 50;
s1.squareInfo();
s2.squareInfo();
s3.squareInfo();
}
}