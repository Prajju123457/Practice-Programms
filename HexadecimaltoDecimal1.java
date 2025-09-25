import java.util.Scanner;
class HexadecimaltoDecimal1
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
hexaToDecimal();
}

static void hexaToDecimal()
{
Scanner sc = new Scanner(System.in);
String hex = sc.next().toUpperCase();
int decimal = 0;
int power = 0;
for(int i = hex.length()-1; i>=0 ; i--)
{
char ch = hex.charAt(i);
int value = 0;

if(ch>='0' && ch<='9')
{
value = ch-'0';
}
else if(ch == 'A') 
value = 10;
else if(ch == 'B') 
value = 11;
else if(ch == 'C') 
value = 12;
else if(ch == 'D') 
value = 13;
else if(ch == 'E') 
value = 14;
else if(ch == 'F') 
value = 15;
else
{
System.out.println("Invalid hexadecimal digit"+ch);
return;
}
decimal = decimal+value*getPow(16,power++);
}
System.out.println(decimal);
}
static int getPow(int b , int e)
{
int result = 1;
for(int i = 1 ; i<=e ; i++)
{
result = result*b;
}
return result;
}
}
