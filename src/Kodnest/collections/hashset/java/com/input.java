package Kodnest.collections.hashset.java.com;
import java.util.*;
public class input {
	public static void main(String[] args) {
		Main m = new Main();
		m.roll = 100;
		m.name = "Suresh";
		
		m.introduce();
		System.out.println(m);
		
		Main n = new Main();
		n.roll = 100;
		n.name = "Suresh";
		
		n.introduce();
		System.out.println(n);
		System.out.println(m == n);
		
		HashSet<Main> hs = new HashSet();
		hs.add(m);
		hs.add(n);
		
	}

}
