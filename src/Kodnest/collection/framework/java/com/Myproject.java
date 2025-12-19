package Kodnest.collection.framework.java.com;

public class Myproject {
public static void main(String[] args) {
	Stack stack = new Stack(5);
	stack.push(100);
	stack.push(200);
	stack.push(300);
	stack.push(400);
	
	stack.display();
	stack.pop();
	stack.pop();
	stack.pop();
	stack.pop();
	stack.display();
	
}
}
