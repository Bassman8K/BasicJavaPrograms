package edu.java.leetcode.linkedlist;

import java.util.HashSet;
import java.util.Hashtable;
import java.util.Set;

public class LinkedListCycle {
  public boolean hasCycle(ListNode head) {
    ListNode curr = head;
    Hashtable<Integer, Integer> hashtable = new Hashtable<>();
    ListNode temp1 = head;
    ListNode temp2 = head;
    while (temp1 != null && temp1.next != null) {
      temp1 = temp1.next.next;
      temp2 = temp2.next;
      if (temp1 == temp2) {
        return true;
      }
    }
    return false;
  }
}
