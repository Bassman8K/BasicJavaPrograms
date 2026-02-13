package edu.java.leetcode.easy;

public class MaxConsecutiveOnes { // Leetcode - Max Consecutive Numbers
  public int findMaxConsecutiveOnes(int[] nums) {
    int absMax = 0;
    int currentMax = 0;
    for (int num : nums) {
      if (num == 1) {
        currentMax++;
        if (currentMax > absMax) {
          absMax = currentMax;
        }
      } else {
        currentMax = 0;
      }
    }
    return absMax;
  }
}
