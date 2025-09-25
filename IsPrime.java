import java.util.Scanner;
class IsPrime
{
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
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
int n = sc.nextInt();				//n=12
for(int i = 2 ; i<=n;i++)			//i=11 && n-i = 1
{
if ((i != 1) && (n-i !=1))
{
if(isPrime(i) && isPrime(n-i))
{
System.out.println(n+"="+i+ "+" +(n-i)) ;
}

}
}
}
}