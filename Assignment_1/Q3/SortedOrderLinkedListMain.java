package com.sunbeam;

public class SortedOrderLinkedListMain {
	
	public static void main(String[] args) {
		
		LinkedList list = new LinkedList();
		
		list.enterSorted(10);
		list.enterSorted(20);
		list.enterSorted(30);
		list.enterSorted(40);
		list.enterSorted(35);
		list.enterSorted(5);
		list.display();
	}

}
