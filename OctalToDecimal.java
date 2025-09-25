import java.util.Scanner;
class OctalToDecimal
{
public static void main(String[] args)
{
System.out.println("Enter the number");
getOctalToDecimal();
}

static void getOctalToDecimal()
{
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int dec = 0;
 int count = 0;
while(n != 0)
{
int rem = n%10;
dec = dec+rem*getPow(8 , count++);
n = n/10;
}
System.out.println(dec);
}

static int getPow(int base , int count)
{
int power = 1;
for(int i = 1;i<=count;i++)
{
power = power * base; 
}
return power;
}
}
