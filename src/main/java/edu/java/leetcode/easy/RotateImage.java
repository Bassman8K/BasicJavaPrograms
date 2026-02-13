package edu.java.leetcode.easy;

import java.util.Arrays;

public class RotateImage {
  public void rotate(int[][] matrix) {
    for (int i = 0; i < matrix.length / 2; i++) {
      for (int j = i; j < matrix.length - 1 - i; j++) {
        int temp = matrix[i][j];
        matrix[i][j] = matrix[matrix.length - 1 - j][i];
        matrix[matrix.length - 1 - j][i] = matrix[matrix.length - 1 - i][matrix.length - 1 - j];
        matrix[matrix.length - 1 - i][matrix.length - 1 - j] = matrix[j][matrix.length - 1 - i];
        matrix[j][matrix.length - 1 - i] = temp;
      }
      System.out.println(Arrays.toString(matrix[i]));
      System.out.println();
    }
    System.out.println();
    for (int[] ints : matrix) {
      System.out.println(Arrays.toString(ints));
    }
    System.out.println();
  }
}
