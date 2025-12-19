
package Kodnest.collection.framework.java.com;

public class Queue {
private int q[];
private int size;
private int front = -1;
private int rear = -1;	


public Queue(int size) {
	q = new int[size];
	this.size = size;
}

public void insert(int value) {
	if(rear == (size -1)) {
		System.out.println("Queue is full");
	}
	
	else {
		rear++;
		q[rear] = value;
	}
}

public void del() {
	if((front == -1 && rear == -1) || (front == size -1)) {
		System.out.println("Queue is empty");
	}
	else {
		front++;
		System.out.println("the queue element is deleted" + q[front]);
	}
}
public void display() {
	if((front == rear) || (front == size -1)) {
		System.out.println("Queue is empty");
	}

else {
	for(int i = front + 1; i <= rear; i++) {
		System.out.println(q[i] + " ");
	}
}
}
}
