import java.util.Scanner;
class HexaDecimalToDecimal
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number");
    hexaDecimalToDecimal(sc.nextInt());
  }
  public static void hexaDecimalToDecimal(int n)
  {
     int count = 0;
     int dec=0;
     while(n !=0)
     {
       int rem = n%10;
        switch(rem)
	{
	 case 'A' : dec = dec+rem*getPow(16,count++);
			break;
	 case 'B' : dec = dec+rem*getPow(16,count++);
			break;
	
        }
     }
  }
}