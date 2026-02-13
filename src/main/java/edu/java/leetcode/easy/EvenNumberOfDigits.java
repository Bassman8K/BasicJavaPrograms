package edu.java.leetcode.easy;

public class EvenNumberOfDigits { // Even Number of Digits
  public int findNumbers(int[] nums) {
    int count = 0;
    for (int num : nums) {
      if (String.valueOf(num).length() % 2 == 0) {
        count++;
      }
    }
    return count;
  }
}
