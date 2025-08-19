package cse;

public class linkedlist {
static class Node{
	int data;
	Node next;
	//consturctor to intialize a node
	Node(int data)
	{
		this.data=data;
		this.next=null;
	}
}
//head of the linked list
private Node head;
//constructor to intialize an empty list
public linkedlist() 
{
	head=null;
}
// function to insert a node at the beginning
public void insertAtBegin(int data) 
{//create a new node
	Node newNode=new Node(data);
	//link the new node to the current head
	newNode.next=head;
	//update the head to point to the current head
	head=newNode;
}
//function to display the linked list
public void displayList()
{
	Node temp=this.head;
	System.out.print("inked list:");
	while(temp!=null) 
	{
		System.out.println(temp.data+"->");
		temp=temp.next;
	}
	System.out.println("NULL");
	}	
//main method to test the linked list
public static void main(String[] args) {
	// create a new linked list
	linkedlist l=new linkedlist();
	// insert node at beginning
	l.insertAtBegin(10);
	l.insertAtBegin(20);
	l.insertAtBegin(30);
	//display the linked list
	l.displayList();
	
}
}
