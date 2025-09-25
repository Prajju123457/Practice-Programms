import java.util.Scanner;
class Vote{
public static void main(String [] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the age ");
double age = sc.nextDouble();

if(age<18)
System.out.println("Not eligible to vote");
else
System.out.println("Eligible to vote");
}}