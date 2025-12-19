package Kodnest.collection.framework.java.com;

public class Stack {
	private int arr[];
	private int size;
	private int top  = -1;
	
	
	public Stack(int size) {
		arr = new int[size];
		this.size = size;
	}
	
	public void push(int value) {
		if(top != arr.length -1) {
			top++;
			arr[top] = value;
		}
		else {
			System.out.println("Stack is full");;
		}
		
	}
	
	public void pop() {
		if(top == -1) {
			System.out.println("Stack is empty");
		}
		else {
			System.out.println("Element is deleted" + arr[top]);
			arr[top] = 0;
			top--;
		}
	}
	public void display() {
		if(top == -1) {
			System.out.println("Stack is empty");
		}
		else {
			for(int i = top; i >= 0; i--) {
				System.out.println(arr[i]);
			}
		}
	}
}
