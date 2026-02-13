package edu.java.leetcode.linkedlist;

public class RemoveNthNodeFromLinkedList {
  public ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode leftNode = head;
    ListNode rightNode = head;
    if (head.next == null) {
      return null;
    }
    int count = 0;
    while (leftNode != null) {
      leftNode = leftNode.next;
      count++;
    }
    if (count == n) {
      head = head.next;
      return head;
    }
    leftNode = head;
    rightNode = rightNode.next;
    int tempCount = count - 1;
    while (tempCount > n) {
      leftNode = leftNode.next;
      rightNode = rightNode.next;
      tempCount--;
    }
    leftNode.next = rightNode.next;
    return head;
  }
  public void printList(ListNode head) {
    ListNode cur = head;
    while (cur != null) {
      System.out.print(cur.val + " ");
      cur = cur.next;
    }
  }
}
