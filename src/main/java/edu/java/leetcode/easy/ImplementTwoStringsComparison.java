package edu.java.leetcode.easy;

public class ImplementTwoStringsComparison {
  public int strStr(String haystack, String needle) {
    if (needle.length() > haystack.length()) {
      return -1;
    }
    if (needle.length() == haystack.length()) {
      if (needle.equals(haystack)) {
        return 0;
      }
      return -1;
    }
    for (int i = 0; i <= haystack.length() - needle.length(); i++) {
      String subString = haystack.substring(i, i + needle.length());
      if (subString.equals(needle)) {
        return i;
      }
    }
    return -1;
  }
}
