package demo;

public class LinkedList {
	// linked list(head, Node) ->needs to be declared
	
	//head
	Node head;                    //Node -> reference variable(pointer)
	
	// create a node
	class Node{
		//declare
		int data;
		Node next;
		
		//init val
		Node(int val)
		{
			data=val;
			next=null;
		}
	}

	//Add element at the beginning
	public void addAtBeg(int i) {
		// TODO Auto-generated method stub
		Node newNode=new Node(i);
		if(head !=null)
		{
			newNode.next=head;
			head=newNode;
		}
		head=newNode;
		System.out.println("inserted successfully!.....");
		
			
	}

	//display elements
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Elements in the list : ");
		Node temp=head;
		while(temp !=null)
		{
			System.out.print(temp.data+" ");
			temp=temp.next;
		}
		System.out.println();
		
	}

	//insert at specific position
	public void insertAtPos(int pos, int val) {
		Node newNode=new Node(val);
		Node temp=head;
		
		for(int i=0;i<pos-1;i++)
		{
			temp=temp.next;
			if(temp ==null)
			{
				throw new IndexOutOfBoundsException("Invalid position : "+pos);
			}
		}
		
		newNode.next=temp.next;
		temp.next=newNode;
		System.out.println("inserted successfully!.....");

		
	}

	//delete at specific position
	public void deleteAtPos(int pos) {
		Node temp=head;
		Node prev=null;

		if(pos ==0)
		{
			deleteAtBeg();
			return;

		}
				for(int i=0;i<pos;i++)
		{
			prev=temp;	//stops at prev of pos
			temp=temp.next; //stops at pos
		}
		
		prev.next=temp.next;
		System.out.println("Deleted Successfully!.....");
		
	}

	public void deleteAtBeg() {
		Node temp=head;
		head=temp.next;
		System.out.println("Deleted Successfully!.....");
		
	}

	public void getPos(int pos) {
		// TODO Auto-generated method stub
		Node temp=head;
		
		
		for(int i=1;i<=pos;i++)
		{
			temp=temp.next;
			if(i==pos)
			{
				System.out.println("Element at the position of "+pos+" : "+temp.data);
			}
		}
		
	}

	public void update(int pos, int val) {
		Node temp=head;
		for(int i=1;i<=pos;i++)
		{
			temp=temp.next;
			if(i==pos)
			{
				temp.data=val;
			}
		}
		System.out.println("Inserted Successfully!......");
	}

	public void deleteAtEnd() {
		if(head==null)
		{
			throw new IndexOutOfBoundsException("Delete attempted on empty list...");
		}
		Node temp=head;
		Node prev=null;
		while(temp.next != null)
		{
			prev=temp;
			temp=temp.next;
			if(temp.next==null)
			{
				prev.next=null;
			}
		}
		
		System.out.println("Deleted Successfully!.....");
	}

	
	

	public void insertAtEnd(int val) {
		// TODO Auto-generated method stub
		Node newNode=new Node(val);
		Node temp=head;
		while(temp !=null)
		{
			temp=temp.next;
			if(temp.next==null)
			{
				temp.next=newNode;
				return;
			}
		}
		
		System.out.println("Inserted Successfully!......");
		
	}

	public void searchElement(int val) {
		int pos=1;
		int result=-1;
		Node temp=head;
		while(temp!=null)
		{
			if(temp.data==val)
			{
				System.out.println("Element found at the position of "+pos);
				result=0;
				return;
			}
			
			temp=temp.next;
			pos++;
		}
		
		if(result==-1)
		{
			System.out.println("Element not found");
		}
	}

	public void contains(int val) {
		System.out.print("Is the list contains the element :");
		boolean isFound=false;
		Node temp=head;
		while(temp!=null)
		{
			if(temp.data==val)
			{
				isFound=true;

			}
			
			temp=temp.next;
			
		}
		
		System.out.println(isFound);
		
	}
	
}	


