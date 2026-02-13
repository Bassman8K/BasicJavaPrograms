package edu.java.leetcode.easy;

public class ValidPalindrome {
  public boolean isPalindrome(String s) {
    if (s.isEmpty()) {
      return true;
    }
    s = s.replaceAll(",\\s+","");
    s = s.toLowerCase();
    int left = 0;
    int right = s.length() - 1;
    while (left < right) {
      if (s.charAt(left) != s.charAt(right)) {
        return false;
      }
      left++;
      right--;
    }
    return true;
  }
}
