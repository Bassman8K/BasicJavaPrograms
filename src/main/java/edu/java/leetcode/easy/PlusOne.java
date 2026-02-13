package edu.java.leetcode.easy;

public class PlusOne {
  public int[] plusOne(int[] digits)  {
    int number = 0;
    int index = 0;
    for (int i = digits.length - 1; i >= 0; i--) {
      number += (int) (digits[i] * Math.pow(10, index));
      index++;
    }
    number++;
    int[] result = new int[digits.length];
    index = result.length - 1;
    int resultIndex = 0;
    while (number > 0) {
      result[resultIndex] = (int) (number / Math.pow(10, index));
      number -= (int) (result[resultIndex] * Math.pow(10, index));
      index--;
      resultIndex++;
    }
    return result;
  }
}
