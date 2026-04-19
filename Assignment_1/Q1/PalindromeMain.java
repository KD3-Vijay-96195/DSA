package com.sunbeam;

public class PalindromeMain {
	
	public static void numPali(int value) {
		
		int temp = value;
		int rev = 0;
		
		while(temp != 0) {
			
			int rem = temp % 10;
			rev = rev*10 + rem;
			temp = temp/10;
		}
		
		if(rev == value) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("Not a palindrome");
		}
	}
	
	
	public static void arrPali(int... arr) {
		
		int i = 0; 
		int j = arr.length-1;
		
		while(i<j) {
			if(arr[i] == arr[j]) {
				i++;
				j--;
				continue;
			}
			else {
				System.out.println("Not a palindrome");
				return;
			}
		}
		
		System.out.println("Palindrome");
	}
	
	public static void strPali(String str) {

		int i = 0;
		int j = str.length()-1;

		while(i<j) {
			if(str.charAt(i) == str.charAt(j)) {
				i++;
				j--;
				continue;
			}
			else {
				System.out.println("Not a palindrome");
				return;
			}
		}

		System.out.println("Palindrome");
	}
	
	public static void main(String[] args) {
		
		numPali(123321);
		
		arrPali(1,2,32,1);
		
		strPali("abcbaa");
	}
	
	

}





















































