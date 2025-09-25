import java.util.Scanner;
class Samethree
{
public static void main(String [] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the integers");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
if(a==b && a==c)
System.out.println(a+","+b+","+c+ "are same");
else
System.out.println("Not same");
}
}
