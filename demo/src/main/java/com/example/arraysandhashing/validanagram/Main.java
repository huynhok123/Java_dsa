package com.example.arraysandhashing.validanagram;

public class Main {

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] travesal = new int[26];
        for (int i = 0; i < s.length(); i++) {
            travesal[s.charAt(i) - 'a']++;
            travesal[t.charAt(i) - 'a']--;
        }
        for (int n : travesal) {
            if (n != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "racecar", t = "carrace";
        System.out.println(isAnagram(s, t));
    }

}
