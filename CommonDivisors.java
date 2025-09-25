import java.util.Scanner;
class CommonDivisors
{
public static void main(String []ar)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
int n = sc.nextInt();
int m = sc.nextInt();
for(int i = 1 ; i<=n;i++)
{
if((n%i == 0) && (m%i == 0))
{
System.out.println(i);
}
}

}
}