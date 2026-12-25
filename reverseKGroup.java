/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        int len = 0;
        ListNode temp = head;
        while(temp != null){
            len++;
            temp = temp.next;
        }
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode grpprev = dummy;
        while(len >= k){
            ListNode kth = grpprev;
            for(int i = 0;i<k;i++){
                kth = kth.next;
            }
            ListNode nextgrp = kth.next;
            ListNode curr = grpprev.next;
            ListNode prev = nextgrp;
            ListNode first = curr;
            for(int i = 0;i<k;i++){
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            grpprev.next = prev;
            grpprev = first;
            len-=k;
        }
        return dummy.next;
    }
}
