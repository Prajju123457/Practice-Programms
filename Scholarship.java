import java.util.Scanner;
class Scholarship
{
public static void main(String[] args)
{
int percentage;
int income;
Scanner sc = new Scanner(System.in);
System.out.println("Enter the percentage");
percentage = sc.nextInt();
System.out.println("Enter the annual income");
income = sc.nextInt();
if(income<200000 && percentage >= 90)
System.out.println("Can apply the scholarship");
else
System.out.println("Cannot apply for scholarship");
}}