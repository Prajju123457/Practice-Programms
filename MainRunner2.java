class Pen
{

}
class Book
{
Book()
{
System.out.println("Book Object created");
System.out.println("");
}
}
class Bag
{
Bag(String name)
{
System.out.println("Bag object created");
System.out.println("The name of the bag is"+name);
}
}
class MainRunner2
{
public static void main(String[] args)
{
Book b1 = new Book();
Bag b2 = new Bag("HP");
Pen p1 = new Pen();
}
}