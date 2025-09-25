class MainArithmetic
{
public static void main(String[] args) 
{
Arithmetic art = new Arithmetic();
art.v1 = 7;
art.v2 = 3;
System.out.println("Sum is"+art.add());
System.out.println("Difference is"+art.sub());
System.out.println("Product is"+art.prod());
System.out.println("Quotient is"+art.div());
System.out.println("Remainder is"+art.rem());
}
}
class Arithmetic
{
int v1,v2;
int add()
{
int sum = v1+v2;
return sum;
}
int sub()
{
int diff = v1-v2;
return diff;
}
int prod()
{
int product = v1*v2;
return product;
}
int div()
{
int quotient = v1/v2;
return quotient;
}
int rem()
{
int remainder = v1%v2;
return remainder;
}

}