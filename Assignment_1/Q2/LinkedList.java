package com.sunbeam;

public class LinkedList 
{
	static class Node{
		private int data;
		private Node next;
		public Node(int value)
		{
			data = value;
			next = null;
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
	
	public void addAfterPosition(int value, int pos)
	{
		Node newnode = new Node(value);
		if(head == null) 
			head = newnode;
		else if(head.next == null) {
			head.next = newnode;
		}
		else if(pos < 1) {
			newnode.next = head;
			head = newnode;
		}
		
		else if(pos == 1)
		{
			newnode.next = head.next;
			head.next = newnode;
		}
		else {
			Node trav = head;
			for(int i = 1; i < pos && trav.next != null; i++)
				trav = trav.next;
			
			newnode.next = trav.next;
			trav.next = newnode;
		}
	}
	
	public void addBeforePosition(int value, int pos) {
		
		Node newnode = new Node(value);
		
		if(head == null)
			head = newnode;
		else if(head.next == null || pos <= 1) {
			newnode.next = head;
			head = newnode;
		}
		else {	
			Node trav = head;
			for(int i = 1; i<pos-1 && trav.next != null; i++)
				trav = trav.next;
			newnode.next = trav.next;
			trav.next = newnode;
		}
	}
	
	public void addAfterData(int value, int data) {
		
		Node newnode = new Node(value);
		
		if(head == null) {
			head = newnode;
			return;
		}
		
		else {
			Node trav = head;
			while(trav.next != null) {
				if(trav.data == data) {
						newnode.next = trav.next;
						trav.next = newnode;
						return;
				}
				else
					trav = trav.next;
			}
			
			if(trav.next == null && trav.data == data) {
				trav.next = newnode;
			}
			else {
				System.out.println("data not found");
			}
		}
	}
	
	public void addBeforeData(int value, int data) {
		Node newnode = new Node(value);
		
		if(head == null) {
			return;
		}
		else if(head.data == data) {
			newnode.next = head;
			head = newnode;
			return;
		}
		else {
			Node trav = head;
			while(trav.next != null) {
				if(trav.next.data == data) {
					newnode.next = trav.next;
					trav.next = newnode;
					return;
				}
					trav = trav.next;
			}
		}
		
	}
	
	public void display() {
		Node trav = head;
		while(trav != null) {
			System.out.print(" "+trav.data);
			trav = trav.next;
		}
		System.out.println("");
		
	}

}




















