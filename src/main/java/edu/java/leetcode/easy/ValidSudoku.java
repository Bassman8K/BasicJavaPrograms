package edu.java.leetcode.easy;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ValidSudoku {
  public boolean isValidSudoku(char[][] board) {
    Set<Character>[] rows = new HashSet[9];
    Set<Character>[] columns = new HashSet[9];
    Set<Character>[] boxes = new HashSet[9];
    for (int i = 0; i < 9; i++) {
      rows[i] = new HashSet<>();
      columns[i] = new HashSet<>();
      boxes[i] = new HashSet<>();
    }

    for (int i = 0; i < 9; i++) {
      for (int j = 0; j < 9; j++) {
        char currentDigit = board[i][j];
        if (currentDigit != '.') {
          int boxIndex = (i / 3) * 3 + (j / 3);
          if (!rows[i].add(currentDigit)) {
            return false;
          }
          if (!columns[j].add(currentDigit)) {
            return false;
          }
          if (!boxes[boxIndex].add(currentDigit)) {
            return false;
          }
        }
      }
    }
    return true;
  }
}
