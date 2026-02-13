package edu.java.leetcode.linkedlist;

import org.apache.logging.log4j.message.MultiformatMessage;

import java.util.ArrayList;
import java.util.Stack;

public class PalindromeLinkedList {
  public boolean isPalindrome(ListNode head) {
    if (head == null) {
      return false;
    }
    if (head.next == null) {
      return true;
    }
    ArrayList<Integer> list = new ArrayList<>();
    ListNode current = head;
    while (current != null) {
      list.add(current.val);
      current = current.next;
    }
    for (int i = 0; i < list.size() / 2; i++) {
      if (!list.get(i).equals(list.get(list.size() - i - 1))) {
        return false;
      }
    }
    return true;
  }
}
