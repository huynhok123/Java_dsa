package com.example.arraysandhashing.groupanagrams.reviewGroupAnagrams1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        String[] s = {"act","pots","tops","cat","stop","hat"};
        List<List<String>> str = groupAnagrams(s);
        System.out.println(str);
    }

    static public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> sameAnagrams = new HashMap<>();
        for(String s : strs){
            int[] arrAciString = new int[26];
            for(char c : s.toCharArray()){
                arrAciString[c - 'a']++;
            }
            String aciString = Arrays.toString(arrAciString);
            sameAnagrams.putIfAbsent(aciString, new ArrayList<>());
            sameAnagrams.get(aciString).add(s);
        }
        return new ArrayList<>(sameAnagrams.values());
    }
}
