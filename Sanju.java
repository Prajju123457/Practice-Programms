import java.util.Scanner;
class Sanju
{
public static void main(String [] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter  number");
int n = sc.nextInt();
if(n%3==0 && n%5==0)
System.out.println("Sanju weds Geetha");
else if (n%5==0)
System.out.println("Geetha");
else if(n%3==0)
System.out.println("Sanju");
else 
System.out.println("Break up");


}}

