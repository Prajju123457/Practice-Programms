import java.util.Scanner;
class Middle
{
public static void main(String [] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter three number");
int a = sc.nextInt();
int b= sc.nextInt();
int c= sc.nextInt();
if(a>b && a<c || a<c && a>b)
System.out.println(a+" is the middle");
else if(b>a && b<c || b<c && b>a)
System.out.println(b+" is the middle");
else if(c>a && c<b || c<a && c>b)
System.out.println(c+" is the middle");
else
System.out.println("Enter differnet numbers");
}
}