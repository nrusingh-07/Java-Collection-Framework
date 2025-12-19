package Kodnest.java.comparableinterface.collection.com;
import java.util.*;
public class App {
public static void main(String[] args) {
	Employee e1 = new Employee(12, "Sandhya", 95000);
	Employee e2 = new Employee(13, "Sagar", 45000);
	Employee e3 = new Employee(14, "Sourav", 85000);
	Employee e5 = new Employee(15, "Sarala", 35000);
	
	
Demo1 d1 = new Demo1();
int res1 = d1.compare(e1, e2);
if(res1 > 0) {
	System.out.println(e1 + " is greater");
}
else {
	System.out.println(e2 + " is greater based on salary");
}

Demo2 d2 = new Demo2();
int res2 = d2.compare(e3, e5);
if(res2 > 0) {
	System.out.println(e3 + " is greater based on name");
}
else {
	System.out.println(e5 + " is greater based on name");
}

Demo3 d3 = new Demo3();
int res3 = d3.compare(e2, e3);
if(res3 > 0) {
	System.out.println(e2 + " is greater based on id");
}
else {
	System.out.println(e3 + " is greater based on id");
}
}
}
