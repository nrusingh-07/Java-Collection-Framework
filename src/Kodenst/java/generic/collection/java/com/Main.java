package Kodenst.java.generic.collection.java.com;

public class Main {
public static void main(String[] args) {
	
	Box<String> stringBox = new Box<>();
	stringBox.setItem("Text Books");
	System.out.println("String item name: " + stringBox.getItem());
	
	Box<Integer> intBox = new Box<>();
	intBox.setItem(100);
	System.out.println("Item number: " + intBox.getItem());
}
}
