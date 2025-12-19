package Kodnest.collection.list.java.com;
import java.util.ArrayList;
import java.util.LinkedList;
public class Demo2 {
public static void main(String[] args) {
	LinkedList ll = new LinkedList();
	ll.add(100);
	ll.add(200);
	ll.add(300);
	ll.add(400);
	System.out.println(ll);
	
	
	ArrayList al = new ArrayList();
	al.add(4);
	al.add(44);
	al.add(444);
	System.out.println(al);
    ll.addAll(al);
    System.out.println("ll -->" + ll);
    ll.addAll(0, al);
    System.out.println("ll -->" + ll);
    System.out.println(al.containsAll(ll));
    System.out.println(ll.containsAll(al));
    
    LinkedList stack = new LinkedList();
    stack.push(100);
    stack.push(200);
    stack.push(300);
    stack.push(400);
    System.out.println("ll as stack -->" + stack);
    System.out.println(stack.pop());
    System.out.println(stack.pop());
    System.out.println(stack.pop());
    System.out.println(stack.pop());
    
    LinkedList queue = new LinkedList();
    queue.add(9);
    queue.add(99);
    queue.add(999);
    System.out.println("ll as queue -->" + queue);
    queue.remove();
    queue.remove();
    queue.remove();
    System.out.println("ll as queue removal " + queue);
    
}
}
