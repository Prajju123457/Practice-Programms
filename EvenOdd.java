import java.util.Scanner;
class EvenOdd
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
int n = sc.nextInt();
if(n/2*2==n)
System.out.println("The number is even");
else
System.out.println("The number is odd");
}
}