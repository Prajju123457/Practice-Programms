import java.util.Scanner;
class EO{
public static void main (String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number");
int n =sc.nextInt();
String st[]={"Even","Odd"};
System.out.println("The number is "+st[n%2]);
}
}