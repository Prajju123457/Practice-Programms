class BinaryToDecimal
{
public static void binaryToDecimal(long n)
{
int count = 0;
long dec = 0;
while(n>0)
{
long rem = n%10;
dec = dec+rem*pow(2,count);
n = n/10;
count++;
}
System.out.println(dec);
}

public static int pow(int n , int p)
{
int pow = 1;
while(p>0)
{
pow = pow*n;
p--;
}
return pow;
}

public static void main(String[] args)
{
binaryToDecimal(1111);

}
}