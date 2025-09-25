class SingleLinkedList1
{
class Node
{
int data;
Node next;
Node(int data)
{
this.data = data;
}
}
Node head;   
void add(int data)   // add the nodes to the last
{
if(head == null)
head = new Node(data);
else
{
Node temp=head;
while(temp.next != null)
{
temp = temp.next;
}
temp.next = new Node(data);
}
}
void addFirst(int data)
{
Node n = new Node(data);
n.next = head;
head = n;
}
public void display()
{
Node temp = head;
while(temp != null)
{
System.out.print(temp.data);
if(temp.next != null)
System.out.print("---->");
temp = temp.next;
}
System.out.println();
}
class SingleLinkedList
{
public static void main(String[] args)
{
SingleLinkedList1 s1 = new SingleLinkedList1();
s1.add(25);
s1.add(5);
s1.add(34);
s1.add(45);

s1.display();

 s1.addFirst(39);
s1.addFirst(98);

s1.display();
}
} 
}