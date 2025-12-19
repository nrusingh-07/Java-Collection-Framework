package Kodnest.collection.framework.java.com;

public class LinkedList {
	class Node {
		int data;
		Node link;
	}

	private Node first;

	public void insertRear(int value) {
		Node ref = new Node();
		ref.data = value;
		ref.link = null;

		if (first == null) {
			first = ref;
		} else {
			Node temp = first;
			while (temp.link != null) {
				temp = temp.link;
			}
			temp.link = ref;
		}
	}

	public void insertFront(int value) {
		Node ref = new Node();
		ref.data = value;
		ref.link = null;

		if (first == null) {
			first = ref;
		} else {
			ref.link = first;
			first = ref;
		}
	}

	public void deleteRear() {
		if (first == null) {
			System.out.println("Deletion is not possible");
		} else {
			Node temp = first;
			while (temp.link.link != null) {
				temp = temp.link;
			}
			System.out.println("Element deleted" + (temp.link.data));
			temp.link = null;
		}
	}

	public void deleteFront() {
		if (first == null) {
			System.out.println("Deletion is not possible");
		} else {
			System.out.println("Element deleted" + (first.data));
			first = first.link;
		}
	}

	public void display() {
		if (first == null) {
			System.out.println("Dispalt is not possible");
		} else {
			Node temp = first;
			while (temp != null) {
				System.out.print((temp.data) + "->");
				temp = temp.link;
			}
		}
		System.out.println();
	}
}
