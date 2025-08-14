package demo;

public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList list=new LinkedList();
		list.addAtBeg(1);
		list.addAtBeg(2);
		list.addAtBeg(3);
		list.addAtBeg(4);
		list.addAtBeg(5);
		list.display();
		
		list.insertAtPos(1,6);
		list.display();
		
		list.deleteAtPos(1);
		list.display();
		
		list.deleteAtBeg();
		list.display();
		
		list.getPos(2);
		
		list.update(2,5);
		list.display();

		list.deleteAtEnd();
		list.display();
		
		list.insertAtEnd(6);
		list.display();

		list.insertAtEnd(8);
		list.display();

		list.searchElement(9);
		list.searchElement(6);
		
		
		
		list.contains(5);
		list.contains(9);




	}

}
