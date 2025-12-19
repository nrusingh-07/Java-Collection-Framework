package Kodnest.collection.list.java.com;
import java.util.ArrayList;
public class demo {
public static void main(String[] args) {
	ArrayList al = new ArrayList();
	al.add(200);
	al.add(300);
	al.add(400);
	al.add(100);
	al.add(700);
	al.add(900);
	al.add(600);
	al.add("Ramu");
	al.add(3.09f);
	al.add(true);
	al.add('X');
	System.out.println(al);
	System.out.println(al.contains(200));
	System.out.println(al.get(2));
	System.out.println(al.indexOf(900));
	System.out.println(al.isEmpty());
	System.out.println(al.add(444));
	System.out.println(al);
	System.out.println(al.getFirst());
	System.out.println(al.getLast());
}
}
