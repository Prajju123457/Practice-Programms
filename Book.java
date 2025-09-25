class BookDetails
{
String bname;
double price;
int pages;
}
class Book
{
public static void main(String[] args)
{
BookDetails b1 = new BookDetails();
b1.bname = "Freedom";
b1.price = 30.34;
b1.pages = 140;
BookDetails b2 = new BookDetails();
b2.bname = "classmate";
b2.price = 60.02;
b2.pages = 200;
BookDetails b3 = new BookDetails();
b3.bname = "Truenote";
b3.price = 30.21;
b3.pages = 150;
System.out.println("Freedom book info");
System.out.println(b1.bname+","+b1.price+","+b1.pages);
System.out.println();
System.out.println("classmate book info");
System.out.println(b2.bname+","+b2.price+","+b2.pages);
System.out.println();
System.out.println("Truenote book info");
System.out.println(b3.bname+","+b3.price+","+b3.pages);


}
}