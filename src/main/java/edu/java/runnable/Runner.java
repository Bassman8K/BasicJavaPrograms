package edu.java.runnable;

import edu.java.codility.medium.CountNonDivisible;
import edu.java.codility.medium.Peaks;
import edu.java.codility.reading.PrimeFactorisation;
import edu.java.codility.reading.SieveOfEratosthenes;
import edu.java.leetcode.easy.*;
import edu.java.leetcode.easy.tree.MaximumDepthOfBinaryTree;
import edu.java.leetcode.easy.tree.TreeNode;
import edu.java.leetcode.linkedlist.*;
import edu.java.leetcode.medium.LongestPalindromicSubString;
import edu.java.leetcode.medium.StringToInteger;

import java.util.Arrays;

public class Runner implements Runnable{

  @Override
  public void run() {
//    LongestSubString lss = new LongestSubString();
//    System.out.println(" ");
//    System.out.println(lss.lengthOfLongestSubstring("abcabcbb"));
//    JavaStringTokens jst = new JavaStringTokens();
//    jst.stringTokens();
//    MedianOfTwoSortedArrays msa = new MedianOfTwoSortedArrays();
//    int[] nums1 = {1, 3};
//    int[] nums2 = {2};
//    System.out.println(msa.findMedianSortedArrays(nums1, nums2));
//    nums1 = new int[] {1, 2};
//    nums2 = new int[] {3, 4};
//    System.out.println(msa.findMedianSortedArrays(nums1, nums2));
//    Flags flags = new Flags();
//    int[] nums = new int[]{1, 5, 3, 4, 3, 4, 1, 2, 3, 4, 6, 2};
//    System.out.println(flags.solution(nums));
//    LongestPalindromicSubString lps = new LongestPalindromicSubString();
//    System.out.println(lps.longestPalindrome("ac"));
//    StringToInteger sti = new StringToInteger();
//    System.out.println(sti.myAtoi("-91283472332"));
//    Peaks peaks = new Peaks();
//    int[] A = {1, 2, 3, 4, 3, 4, 1, 2, 3, 4, 6, 2};
//    System.out.println(peaks.solution(A));
//    int[] nums1 = {1, 2, 2, 1};
//    int[] nums2 = {2, 2};
//    IntersectionBetweenTwoArraysII ibt = new IntersectionBetweenTwoArraysII();
//    System.out.println(Arrays.toString(ibt.intersect(nums1, nums2)));
//    PlusOne po = new PlusOne();
//    int[] nums = {9};
//    System.out.println(Arrays.toString(po.plusOne(nums)));
//    MoveZeroes mz = new MoveZeroes();
//    int[] nums = {0, 1, 0, 3, 12};
//    mz.moveZeroes(nums);
//    System.out.println(Arrays.toString(nums));
//    String s = "rat";
//    String t = "car";
//    ValidAnagram va = new ValidAnagram();
//    System.out.println(va.isAnagram(s, t));
//    String s = "A man, a plan, a canal: Panama";
//    ValidPalindrome vp = new ValidPalindrome();
//    System.out.println(vp.isPalindrome(s));
//    SieveOfEratosthenes sieve = new SieveOfEratosthenes();
//    System.out.println(Arrays.toString(sieve.sieveOfEratosthenes(20)));
//    PrimeFactorisation pf = new PrimeFactorisation();
//    System.out.println(Arrays.toString(pf.array(100)));
//    CountNonDivisible cnd = new CountNonDivisible();
//    System.out.println(Arrays.toString(cnd.solution(new int[]{3, 1, 2, 3, 6})));
//    ImplementTwoStringsComparison comparison = new ImplementTwoStringsComparison();
//    System.out.println(comparison.strStr("abc", "c"));
//    StringToInteger stringToInteger = new StringToInteger();
//    System.out.println(stringToInteger.myAtoi("-91283472332"));
//    RemoveNthNodeFromLinkedList removeNthNodeFromLinkedList = new RemoveNthNodeFromLinkedList();
//    ReverseLinkedList rll = new ReverseLinkedList();
//    ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
//    ListNode result = rll.reverseList(head);
//    rll.printList(result);
//    MergeTwoLists mtl = new MergeTwoLists();
//    ListNode list1 = new ListNode(-9, new ListNode(3));
//    ListNode list2 = new ListNode(5, new ListNode(7));
//    ListNode merged = mtl.mergeTwoLists(list1, list2);
//    list1.printList(merged);
//    ListNode head = new ListNode(1);
//    PalindromeLinkedList pll = new PalindromeLinkedList();
//    System.out.println(pll.isPalindrome(head));
    MaximumDepthOfBinaryTree maximumDepthOfBinaryTree = new MaximumDepthOfBinaryTree();
    TreeNode root = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
    System.out.println(maximumDepthOfBinaryTree.maxDepth(root));
  }
}
