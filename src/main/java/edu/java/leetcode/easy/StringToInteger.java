package edu.java.leetcode.easy;

import java.util.Stack;

public class StringToInteger {
  public int myAtoi(String s) {
    int res = 0;
    s = s.trim();
    s = s.toLowerCase();
    s = s.replaceAll(" ", "");
    s = s.strip();
    if (s.isEmpty()) {
      return 0;
    }
    boolean negative = false;
    for (int i = 0; i < s.length(); i++) {
      if (i == 0 && s.charAt(i) == '-') {
        negative = true;
        i++;
        continue;
      }
      char ch = s.charAt(i);
      if (Character.isDigit(ch)) {
        if (res * 10 + ch - '0' > Integer.MAX_VALUE) {
          return Integer.MAX_VALUE;
        }
        res = res * 10 + ch - '0';
      } else {
        break;
      }
    }
    return negative ? -res : res;
  }
}
