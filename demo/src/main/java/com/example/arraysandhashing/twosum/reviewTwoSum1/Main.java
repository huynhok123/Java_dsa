package com.example.arraysandhashing.twosum.reviewTwoSum1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        int[] nums = {3,4,5,6};
        int[] res = twoSum(nums, 7);
        System.out.println(Arrays.toString(res));
    }

    static public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> checkTarger = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (checkTarger.containsKey(target - nums[i])) {
                return new int[]{checkTarger.get(target - nums[i]), i};
            }
            checkTarger.put(nums[i], i);
        }
        return new int[]{};
    }
}
