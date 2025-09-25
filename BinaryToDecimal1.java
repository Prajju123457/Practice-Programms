import java.util.Scanner;
class BinaryToDecimal
{
public static void main(String[] args)
{
System.out.println("Enter the number");
binaryToDecimal();
}

static void binaryToDecimal()
{
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();

String bin = "";
while(n != 0)
{
int rem = n%2;
bin = rem + bin;
n/=2;
}
System.out.println(bin);

}
}