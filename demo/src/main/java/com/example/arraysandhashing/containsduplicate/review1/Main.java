package com.example.arraysandhashing.containsduplicate.review1;

import java.util.Set;
import java.util.HashSet;

public class Main{
    public static void main(String[] args){
        int[] nums1 = {1,2,3,4,5};
        int[] nums2 = {1,2,3,4,5,4};
        System.err.println(hasDuplicate(nums1));
        System.err.println(hasDuplicate(nums2));
    }
    
    public static boolean hasDuplicate(int[] nums){
        Set<Integer> duplicate = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if(duplicate.contains(nums[i])) return true;
            duplicate.add(nums[i]);
        }
        return false;
    }
}