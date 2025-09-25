import java.util.Scanner;
class Experience
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the years of experience and skill of a employee");
int exp = sc.nextInt();
String skill = sc.next();
if(exp > 2 && skill.equalsIgnoreCase("Python") || skill.equalsIgnoreCase("Java"))
System.out.println("eligible to attend the interview");
else
System.out.println("Not eligible to attend the interview");
}
}