import java.util.Scanner;
class NumberMenu
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
do{
System.out.println("1.Prime or not");
System.out.println("2.Odd or even");
System.out.println("3.Sum of the digits of the number");
System.out.println("4.Exit");
int choice = sc.nextInt();

switch(choice)
{
case 1:System.out.println("Enter the number");
int n = sc.nextInt();
boolean result = isPrime(n);
System.out.println("The given no is Prime?" +result);
break;
case 2:System.out.println("Enter the number:");
int n1 = sc.nextInt();
String res = oddOrEven(n1);
System.out.println("The given number is " +res);
break;
case 3:System.out.println("Enter the number");
int n2 = sc.nextInt();
int sum = sumOfDigits(n2);
System.out.println("THe sum of digits of the number is"+sum);
break;
case 4:
return;
}
}while(true);
}
static boolean isPrime(int n)
{
//Scanner sc = new Scanner(System.in);//
//System.out.println("Enter the number");//
//n = sc.nextInt();//
for(int i=2;i<=n;i++)
{
if(n%i==0)
{
return false;
}
}
return true;
}
static String oddOrEven(int n)
{
//Scanner sc = new Scanner(System.in);
//System.out.println("Enter the number");
//n = sc.nextInt();
for(int i=1;i<=n;i++)
{
if(n%2 == 0)
{
return "even";
}
}
return "odd";
}

static int sumOfDigits(int n)
{
//Scanner sc = new Scanner(System.in);
//System.out.println("Enter the number");
//n = sc.nextInt();
int sum = 0;
while(n!=0)
{
sum = sum + (n%10);
n = n/10;
}
return sum;
}
}