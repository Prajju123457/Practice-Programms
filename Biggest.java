class Biggest
{
public static void main(String [] args)
{
biggest(10,20,30);
biggest(23,43,2);
biggest(143,234,11);
biggest(1,54,2);
}

static void biggest(int x , int y , int z)
{
if(x>y && x>z)
{
System.out.println(x+ " is biggest");
}
else if(y>z)
{
System.out.println(y+" is biggest");
}
else
{
System.out.println(z+"is biggest");
}
}
}