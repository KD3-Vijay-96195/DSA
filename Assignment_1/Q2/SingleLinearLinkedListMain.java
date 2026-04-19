package com.sunbeam;

public class SingleLinearLinkedListMain 
{
	public static void main(String[] args) {
		
		LinkedList list = new LinkedList();
		
//		list.addAfterPosition(5, 1);
//		list.addAfterPosition(6, 1);
//		list.addAfterPosition(7, 1);
//		list.addAfterPosition(8, 1);
//		list.addAfterPosition(10, 5);
//		list.addAfterPosition(22, -1);
//		list.addAfterPosition(33, 3);
//		
//		list.addBeforePosition(300, 1);
//		list.addBeforePosition(400, 5);
//
//		list.display();
//		
//		list.addAfterData(500, 400);
//		list.addAfterData(555, 500);
//		list.addAfterData(555, 500);
		
		list.addAfterData(50,1);
		list.addAfterData(100,50);
		list.addAfterData(200,50);
		
		list.display();
		
		list.addBeforeData(333,100);
		list.display();
	}

}
