package edu.java.leetcode.medium;

public class StringToInteger {
  public int myAtoi(String s) {
    s = s.trim();
    if (s.isEmpty()) {
      return 0;
    }
    boolean isNegative = false;
    if (s.charAt(0) == '-') {
      isNegative = true;
      s = s.substring(1);
    }
    else if (s.charAt(0) == '+') {
      s = s.substring(1);
    }
    long result = 0;
    for (int i = 0; i < s.length(); i++) {
      if (s.charAt(i) < '0' || s.charAt(i) > '9') {
        break;
      }
      int digit = s.charAt(i) - '0';
      if (result * 10 + digit > Integer.MAX_VALUE) {
        return isNegative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
      } else {
        result = result * 10 + digit;
      }
    }
    return isNegative ? (int) -result : (int)result;
  }
}
