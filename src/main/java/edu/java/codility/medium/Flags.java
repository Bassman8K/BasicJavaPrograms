package edu.java.codility.medium;

import java.util.ArrayList;
import java.util.Arrays;

public class Flags {
  public int solution(int[] A) {
    if (A.length < 3) {
      return 0;
    }
    ArrayList<Integer> peaks = new ArrayList<>();
    for (int i = 1; i < A.length - 1; i++) {
      if (A[i] > A[i - 1] && A[i] > A[i + 1]) {
        peaks.add(i);
      }
    }
    if (peaks.size() < 2) {
      return peaks.size();
    }
    int m = 0;
    int c;
    for (int k = Math.min(peaks.size(), (int) (Math.sqrt(A.length))) + 1; k >= 1; k--) {
      int lastF = 0;
      c = 1;
      for (int i = 1; i < peaks.size(); i++) {
        if (peaks.get(i) - peaks.get(lastF) >= k && c < k) {
          c++;
          lastF = i;
        }
      }
      if (c < m) {
        return m;
      } else if (m < c) {
        m = c;
      }
    }
    return m;
  }
}
