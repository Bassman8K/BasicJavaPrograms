package edu.java.codility.medium;

import java.util.ArrayList;
import java.util.Arrays;

public class CountSemiPrimes {
//  public int[] solution(int N, int[] P, int[] Q) {
//    int[] primes = new int[N + 1];
//    Arrays.fill(primes, 1);
//    primes[0] = 0;
//    primes[1] = 0;
//    for (int i = 2; i * i <= N; i++) {
//      if (primes[i] == 0) {
//        int k = i * i;
//        while (k <= N) {
//          primes[k]++;
//          k += i;
//        }
//      }
//    }
//    int[] allSemiPrimes = new int[N + 1];
//    Arrays.fill(allSemiPrimes, 0);
//    for (int i = 0; i <= N; i++) {
//      for (int j = 0; j <= N; j++) {
//        if (primes[i] * primes[j] == 1 && i * j <= N) {
//          allSemiPrimes[i * j]++;
//        }
//        if (i * j > N) {
//          break;
//        }
//      }
//    }
//    int[] semiPrimes = new int[N + 1];
//    Arrays.fill(semiPrimes, 0);
//    int[] semiPrimesSums = new int[N + 1];
//    Arrays.fill(semiPrimesSums, 0);
//    int s = 0;
//    for (int i = 0; i < N + 1; i++) {
//      s += allSemiPrimes[i];
//      semiPrimesSums[i] = s;
//    }
//    for (int i = 0; i < P.length; i++) {
//      semiPrimes
//    }
//  }
}
