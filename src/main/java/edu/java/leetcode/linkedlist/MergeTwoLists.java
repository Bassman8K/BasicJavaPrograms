package edu.java.leetcode.linkedlist;

public class MergeTwoLists {
  public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    if (list1 == null) {
      return list2;
    } else {
      if (list2 == null) {
        return list1;
      }
    }
    ListNode resultNode = new ListNode();
    ListNode temp1 = list1;
    ListNode temp2 = list2;
    ListNode tempResult = resultNode;
    while (temp1 != null && temp2 != null) {
      if (temp1.val <= temp2.val) {
        tempResult.next = temp1;
        temp1 = temp1.next;
      } else {
        tempResult.next = temp2;
        temp2 = temp2.next;
      }
      tempResult = tempResult.next;
    }
    while (temp1 != null) {
      tempResult.next = temp1;
      temp1 = temp1.next;
      tempResult = resultNode.next;
    }
    while (temp2 != null) {
      tempResult.next = temp2;
      temp2 = temp2.next;
      tempResult = resultNode.next;
    }
    return resultNode.next;
  }
}
