import java.util.Scanner;
class Cequal{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter two numbers");
int a = sc.nextInt();
int b = sc.nextInt();
String rs = (a == b)?"equal":"Not equal";
System.out.println("Numbers are "+rs);
}}