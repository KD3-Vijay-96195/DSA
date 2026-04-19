package com;
public class LastOccurrence {

    public static int findLastOccurrence(int[] arr, int key) {
        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                index = i;
            }
        }

        return index;
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 5, 3, 5, 4};
        int key = 5;

        int result = findLastOccurrence(arr, key);

        if (result != -1)
            System.out.println("Last occurrence at index: " + result);
        else
            System.out.println("Not found");
    }
}