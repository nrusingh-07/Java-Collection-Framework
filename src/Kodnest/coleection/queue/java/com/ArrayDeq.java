package Kodnest.coleection.queue.java.com;
import java.util.*;
public class ArrayDeq {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enetr the value of n: ");
	int n = sc.nextInt();
	ArrayDeque<Integer> dq = new ArrayDeque();
	for(int i = 0; i < n; i++) {
		int element = sc.nextInt();
	dq.add(element);
	}
	System.out.println(dq);
	for(int x : dq) {
	System.out.println(dq.poll());
	
}
}
}