import java.util.Scanner;
class ReverseDigits
{
public static void main(String [] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
int n = sc.nextInt();
int result = getReverse(n);
System.out.println("The reverse of the number is " +result);

}

static int getReverse(int n)
{
int reverse = 0;
while(n!= 0)
{
int d = n%10;
reverse = reverse * 10 + d;
n = n/10;
}
return reverse;
}
}