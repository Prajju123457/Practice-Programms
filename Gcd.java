import java.util.Scanner;
class Gcd{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("enter two numbers");
int n =sc.nextInt();
int m =sc.nextInt();
int result = getGcd(n,m);
System.out.println(result);
} 
public static int getGcd(int n , int m)
{
int i;
for(i = 1 ; i<=n && i<= m ; i++)
{
int fact=0;
if((n%i==0)&&(m%i==0))
{
System.out.println(i);
}

}
return i;
}



}
