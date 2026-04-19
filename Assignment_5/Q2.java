package com;
import java.util.HashMap;

public class WordCount {

    public static void countWords(String line) {
        HashMap<String, Integer> map = new HashMap<>();

        String[] words = line.toLowerCase().split("\\s+");

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }
    }

    public static void main(String[] args) {
        String line = "Java Array";
        countWords(line);
    }
}