package edu.java.leetcode.medium;

public class LongestPalindromicSubString {
  public boolean isPalindrome(String s) {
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
  public String longestPalindrome(String s) {
    if (s.length() < 2) {
      return s;
    }
    for (int length = s.length() - 1; length > 0; length--) {
      for (int start = 0; start < s.length(); start++) {
        int end = start + length;
        String substring = s.substring(start, end);
        if (isPalindrome(substring)) {
          return substring;
        }
      }
    }
    return "";
  }
}
