package com.sunbeam;

public class LinkedList {
	
	static class Node{
		private int data;
		private Node next;
		private Node prev;
		public Node(int value) {
			data = value;
			next = null;
			prev = null;
		}
	}
	
	private Node head;
	
	public LinkedList() {
		head = null;
	}
	
	public boolean isEmpty()
	{
		return head == null;
	}
	
	public void enterSorted(int value) {
		Node newnode = new Node(value);
		
		if(head == null) {
			head = newnode;
		}
		else if(newnode.data >= head.data) {
			Node trav = head;
			while(trav.next != null && trav.next.data < newnode.data) {
				trav = trav.next;
			}
			if(trav.next == null) {
				newnode.prev = trav;
				trav.next = newnode;
				
			}
			else {
				newnode.next = trav.next;
				newnode.prev = trav;
				trav.next.prev = newnode;
				trav.next = newnode;
			}
		}
		else if(newnode.data < head.data) {
			
			newnode.next = head;
			head.prev = newnode;
			head = newnode;
		}
		else {
			System.out.println("invalid data");
		}
	}
	
	public void display() {
		
		if(head == null) {
			System.err.println("head is null");
			return;
		}
		else {
			Node trav = head;
			while(trav != null){
				System.out.println(" "+trav.data);
				trav = trav.next;
			}
			System.out.println("");
		}
	}
	
	
}





































