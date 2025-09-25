import java.util.Scanner;
class CAscending{
public static void main(String[]args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter three numbers");
int a = sc.nextInt();
int b = sc.nextInt();
int c = sc.nextInt();
int max = (a>b && a>c)?a:(b>c)?b:c;
int min = (a<b && a<c)?a:(b<c)?b:c;
int mid = (a+b+c)-(max+min);
System.out.println("Asc:"+min+","+mid+","+max);
System.out.println("Des:"+max+","+mid+","+min);
}}