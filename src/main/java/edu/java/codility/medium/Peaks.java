package edu.java.codility.medium;

import java.util.ArrayList;

public class Peaks {
  public int solution(int[] A) {
    if (A.length < 3) {
      return 0;
    }
    int[] peaks = new int[A.length];
    int peakSum = 0;
    for (int i = 1; i < A.length - 1; i++) {
      if (A[i] > A[i - 1] && A[i] > A[i + 1]) {
        peaks[i] = 1;
        peakSum += 1;
      }
    }
    if (peakSum == 0) {
      return 0;
    }
    for (int k = peakSum; k >= 2; k--) {
      if (A.length % k != 0) {
        continue;
      }
      int n = A.length / k;
      int count = 0;
      int i = 0;
      for (i = 0;  i < peaks.length; i++) {
        count += peaks[i];
        if (((i + 1) % n == 0) && count < 1) {
          break;
        } else if ((i + 1) % n == 0) {
          count = 0;
        }
      }
      if (i >= A.length) {
        return k;
      }
    }
    return 1;
  }
}
