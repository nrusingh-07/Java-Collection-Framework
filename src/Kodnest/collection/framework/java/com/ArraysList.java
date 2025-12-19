package Kodnest.collection.framework.java.com;
import java.util.ArrayList;
import java.util.Scanner;
public class ArraysList {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	
	ArrayList<Integer> list = new ArrayList<>();
	for(int i = 0; i < n; i++) {
		list.add(sc.nextInt());
	}
	System.out.println("The sizes of ArrayList -->" + list.size());
	
	System.out.print("Elements");
	for(int x : list) {
		System.out.print(x + " ");
	}
	sc.close();
}
}
