package Kodnest.coleection.queue.java.com;
import java.util.*;
public class ArraydqUseStack {
public static void main(String[] args) {
	ArrayDeque stack = new ArrayDeque();
	stack.add(10);
	stack.add(20);
	stack.add(30);
	System.out.println(stack);
	System.out.println(stack.pollLast());
	System.out.println(stack.pollLast());
	System.out.println(stack.pollLast());
}
}
