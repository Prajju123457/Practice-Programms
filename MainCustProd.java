class MainCustProd
{
public static void main(String[] args)
{
System.out.println("Main method started");
Customer c1 = new Customer(123,"Ramesh",9876543210L);
Customer c2 = new Customer(124,"Rakesh",9876532110L);
Product p1 = new Product(321,"Mobile",10000);
Product p2 = new Product(322,"Laptop",200000);
p1.prodInfo();
p2.prodInfo();
c1.custInfo();
c2.custInfo();
System.out.println("Main method ends");
}
}
class Customer
{
int cid;
String cname;
long phone;
Customer(int cid , String cname , long phone)
{
this.cid = cid;
this.cname = cname;
this.phone = phone;
}
void custInfo()
{
System.out.println("The customer details are");
System.out.println("The id of the customer is "+cid);
System.out.println("The name of the customer is "+cname);
System.out.println("The phone number of the customer is "+phone);
}
}
class Product
{
int pid;
String pname;
int price;
Product(int pid , String pname , int price)
{
this.pid = pid;
this.pname = pname;
this.price = price;
}
void prodInfo()
{
System.out.println("The product details are");
System.out.println("The id of the Product is "+pid);
System.out.println("The name of the Product is "+pname);
System.out.println("The price of the product is "+price);
}
}