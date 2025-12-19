package Kodnest.collection.framework.java.com;

public class myProj {
public static void main(String[] args) {
	Queue q = new Queue(5);
	q.insert(100);
	q.insert(200);
	q.insert(300);
	q.insert(400);
	q.insert(500);
	q.display();
	q.del();
	q.del();
	q.del();
	q.del();
	q.del();
	q.display();
}
}
