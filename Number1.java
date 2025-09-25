class Number1
{
public static void main(String [] args)
{
Scanner sc = new Scanner(System.in);
do{
System.out.println("1.Check for Prime");
System.out.println("2.Odd or even");
System.out.println("3.Sum of digits of number");
System.out.println("4.Exit");
int choice = sc.nextInt();
switch(choice)
{
case 1:
System.out.println("Enter a number");
int n = sc.nextInt();
boolean result = isPrime(n);
System.out.println("Given number is Prime?"+result);
break;
case 2:
System.out.println("Enter a number");
int n = sc.nextInt();
int res = oddOrEven(n);
System.out.println("Given no is " +res);
case 3:
System.out.println("Enter the number:");
int n = sc.nextInt();
int result = sumOfDigits(n);
System.out.println("Given no is " +result);
case 4:
return;
default:
System.out.println("Invalid choice")
}
}while(true);
}
static boolean isPrime(int n)
{
for(int i=2;i<=n/2;i++)
{
if(n % i==0)
{
return false;
}
}
return true;
}
static void oddOrEven(int n)
{
if(n%2==0)
System.out.println("The number is even");
else
System.out.println("The number is odd");
}
static void sumOfDigits(int n)
{
int n = sc.nextInt();
int sum = 0;
while(n! = 0)
{
int d = n%10;
}
{

}
