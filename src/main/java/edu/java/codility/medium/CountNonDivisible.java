package edu.java.codility.medium;


import java.util.ArrayList;
import java.util.Arrays;

public class CountNonDivisible {
  public int[] solution(int[] A) {

    ArrayList<Integer> nonDivisibles = new ArrayList<>();
    int maxSize = 0;
    for (int value : A) {
      maxSize = Math.max(value, maxSize);
    }
    int[] counts = new int[maxSize + 1];
    Arrays.stream(A).forEach(value -> counts[value]++);
    for (int k : A) {
      int s = 0;
      for (int j = 1; j * j <= k; j++) {
        if (k % j == 0) {
          s += counts[j];
          if (k / j != j) {
            s += counts[k / j];
          }
        }
      }
      nonDivisibles.add(A.length - s);
    }
    return nonDivisibles.stream().mapToInt(Integer::intValue).toArray();
  }
}
