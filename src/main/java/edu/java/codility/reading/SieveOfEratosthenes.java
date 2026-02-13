package edu.java.codility.reading;

import java.util.ArrayList;
import java.util.Arrays;

public class SieveOfEratosthenes {
  public boolean[] sieveOfEratosthenes(int n) {
    boolean[] sieve = new boolean[n + 1];
    ArrayList<Integer> primes = new ArrayList<>();
    Arrays.fill(sieve, true);
    sieve[0] = sieve[1] = false;
    int i = 2;
    while (i * i <= n) {
      if (sieve[i]) {
        primes.add(i);
        int k = i * i;
        while (k <= n) {
          sieve[k] = false;
          k += i;
        }
      }
      i += 1;
    }
    printPrimes(primes);
    return sieve;
  }
  public void printPrimes(ArrayList<Integer> primes) {
    for (int prime : primes) {
      System.out.println(prime);
    }
  }
}
