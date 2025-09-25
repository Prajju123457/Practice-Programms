class Calculator{
public static void main(String[] args)
{
addition(10,20);
subtraction(20,10);
multiplication(50,2);
division(6,2);
}
public static void addition(int a , int b)
{
int add;
add = a +b;
System.out.println("Addition of " +a+ " and " +b+ " is " +add);
}
public static void subtraction(int a, int b )
{
int sub;
sub = a-b;
System.out.println("Subtraction of " +a+ " and " +b+ " is "+sub);
}
public static void multiplication(int a , int b)
{
int product;
product = a*b;
System.out.println("Multiplication  of " +a+ " and " +b+ " is "+product);
}
public static void division(int a , int b)
{
int quotient;
quotient = a/b;
System.out.println("Quotient of " +a+ " and " +b+ " is "+quotient);
}
}
