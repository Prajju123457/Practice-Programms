import java.util.Scanner;
class DecimalToHexaDecimal
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
hexaDecimalToDecimal(sc.nextInt());


}
static void hexaDecimalToDecimal(int n)
{
String hexa = "";

while(n != 0)
{
int rem = n%16;
switch(rem)
{
case 10 : hexa = 'A' + hexa;
break;
case 11 : hexa = 'B' + hexa;
break;
case 12 : hexa = 'C' + hexa;
break;
case 13 : hexa = 'D' + hexa;
break;
case 14 : hexa = 'E' + hexa;
break;
case 15 : hexa = 'F' + hexa;
break;
default : hexa = rem + hexa;
}
n = n/16;
}
System.out.println(hexa);
}
}