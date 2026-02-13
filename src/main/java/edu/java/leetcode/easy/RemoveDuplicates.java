package edu.java.leetcode.easy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class RemoveDuplicates {
  public int removeDuplicates(int[] nums) {
    Set<Integer> set = new TreeSet<>();
    for (int i = 0; i < nums.length; i++) {
      set.add(nums[i]);
    }
    ArrayList<Integer> list = new ArrayList<>(set);
    for (int i = 0; i < list.size(); i++) {
      nums[i] = list.get(i);
    }
    return set.size();
  }
}
