import java.util.Scanner;
class Cube
{
static void Cube(int n)
{
int x;
for(int i=1;i<=n;i++)
{
 x = i*i*i;

System.out.println(i+"^" +3+ "=" +x);
}}
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
int n = sc.nextInt();
Cube(n);
}
}