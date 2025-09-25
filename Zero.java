import java.util.Scanner;
class Zero{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
int n = sc.nextInt();
if(n==0)
System.out.println("The number "+n+"is zero");
else
System.out.println("The number "+n+"is non zero");
}
}