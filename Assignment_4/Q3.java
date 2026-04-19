package com;
public class NthOccurrence {

    public static int findNthOccurrence(int[] arr, int key, int n) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                count++;
                if (count == n)
                    return i;
            }
        }

        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {5, 2, 5, 3, 5, 4};
        int key = 5;
        int n = 3;

        int index = findNthOccurrence(arr, key, n);

        if (index != -1)
            System.out.println("Found at index: " + index);
        else
            System.out.println("Not found");
    }
}