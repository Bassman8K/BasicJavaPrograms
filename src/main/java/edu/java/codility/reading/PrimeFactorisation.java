package edu.java.codility.reading;

import java.util.Arrays;

public class PrimeFactorisation {
  public int[] array(int n) {
    int[] factors = new int[n + 1];
    Arrays.fill(factors, 0);
    int i = 2;
    while (i * i <= n) {
      if (factors[i] == 0) {
        int k = i * i;
        while (k <= n) {
          if (factors[k] == 0) {
            factors[k] = i;
          }
          k += i;
        }
      }
      i++;
    }
    return factors;
  }
}
