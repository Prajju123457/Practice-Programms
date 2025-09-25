import java.util.Scanner;
class NumberMenu1
{
public static void main(String [] args)
{
Scanner sc = new Scanner(System.in);
do{
System.out.println("1.Check whether the number is perfect number or not");
System.out.println("2.To find the power of a number");
System.out.println("3.Reverse of a number");
System.out.println("4.Exit");
int choice = sc.nextInt();
switch(choice)
{
case 1:System.out.println("Enter the number");
 int n= sc.nextInt();
 String result = isPerfect(n);
System.out.println("The given number is" + result);
break;
case 2:System.out.println("Enter the number");;
int b = sc.nextInt();
int e = sc.nextInt();
int power= power(b,e);
System.out.println("The power of a number is"+power);
break;
case 3:System.out.println("Enter the number");
int n2 = sc.nextInt();
int rev	= reverse(n2);
System.out.println("The reverse of a number is" +rev);
break;
case 4:return;
default:
System.out.println("Invalid choice");
}
}while(true);
}
static String isPerfect(int n)
{
int sum = 0;
for(int i=1;i<=n/2;i++)
{
if(n%i == 0)
{
sum = sum +i;
}
if(sum == n)
{
return "perfect number";
}
}
return "not an perfect number";
}
static int power(int base , int exp)
{
int result = 1;
for(int i =1;i<=exp;i++)
{
result = result * base;
}
return result;
}
static int reverse(int n)
{
int reverse = 0;
while(n != 0)
{
int d = n %10;
reverse = reverse * 10 +d;
n = n/10;
}
return reverse;
}
}