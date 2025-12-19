package Kodnest.collection.framework.java.com;

public class MyLinkProj {
public static void main(String[] args) {
	LinkedList ll = new LinkedList();
	ll.insertRear(100);
	ll.insertRear(200);
	ll.insertRear(300);
	ll.display();
	ll.insertFront(99);
	ll.insertFront(999);
	ll.display();
	ll.deleteRear();
	ll.display();
	ll.deleteFront();
	ll.display();
	
}
}
