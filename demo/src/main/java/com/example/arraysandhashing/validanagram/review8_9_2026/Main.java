package com.example.arraysandhashing.validanagram.review8_9_2026;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

    }

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> countChar = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (countChar.containsKey(c)) {
                countChar.put(c, countChar.get(c) + 1);
            } else {
                countChar.put(c, 1);
            }
        }
        for (int i = 0; i < s.length(); i++) {
            char c = t.charAt(i);
            if (!countChar.containsKey(c)) {
                return false;
            } else {
                int count = countChar.get(c) - 1;
                if (count < 0) {
                    return false;
                }
                countChar.put(c, count);
            }
        }

        for (Map.Entry<Character, Integer> entry : countChar.entrySet()) {
            if (entry.getValue() != 0) {
                return false;
            }
        }
        return true;
    }
}
