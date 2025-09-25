import java.util.Scanner;
class Bigfour
{
public static void main(String [] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the four numbers");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
int d=sc.nextInt();
if(a>b && a>c && a>d)
System.out.println(a+" is greatest");
else if(b>c && b>d )
System.out.println(b+"is greatest");
else if(c>d)
System.out.println(c+"is greatest");
else
System.out.println(d+"is greatest");
}
}


