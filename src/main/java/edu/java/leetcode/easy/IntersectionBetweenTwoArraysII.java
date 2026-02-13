package edu.java.leetcode.easy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;


public class IntersectionBetweenTwoArraysII {
  public int[] intersect(int[] nums1, int[] nums2) {
    HashMap<Integer, Integer> map = new HashMap<>();
    ArrayList<Integer> list = new ArrayList<>();
    for (int i : nums1) {
      map.put(i, map.getOrDefault(i, 0) + 1);
    }
    for (int j : nums2) {
      if (map.containsKey(j) && map.get(j) > 0) {
        map.put(j, map.get(j) - 1);
        list.add(j);
      }
    }
    int[] result = new int[list.size()];
    System.arraycopy(list, 0, result, 0, list.size());
    return result;
  }
}
