package edu.java.leetcode.hard;

public class MedianOfTwoSortedArrays {
  public double findMedianSortedArrays(int[] nums1, int[] nums2) {
    int resultLength = nums1.length + nums2.length;
    int resultIndex = 0;
    int[] result = new int[resultLength];
    double lhs = 0;
    double rhs = 0;
    int i = 0;
    int j = 0;
    while (resultIndex < (resultLength / 2) + 1) {
      if (i >= nums1.length || j >= nums2.length) {
        if (i < nums1.length) {
          result[resultIndex] = nums1[i];
          i++;
        }
        else if (j < nums2.length) {
          result[resultIndex] = nums2[j];
          j++;
        }
      } else {
        if (nums1[i] < nums2[j]) {
          result[resultIndex] = nums1[i];
          i++;
        } else {
          result[resultIndex] = nums2[j];
          j++;
        }
      }
      if (resultIndex == resultLength / 2 - 1) {
        lhs = result[resultIndex];
      }
      if (resultIndex == resultLength / 2) {
        rhs = result[resultIndex];
      }
      resultIndex++;
    }
    if (resultLength % 2 == 0) {
      return (lhs + rhs) / 2;
    } else {
      return rhs;
    }
  }
}
