
package com.example.arraysandhashing.containsduplicate;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            }
            seen.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        int[] nums2 = {1, 1};
        System.out.println(hasDuplicate(nums));
        System.out.println(hasDuplicate(nums2));
    }
}
