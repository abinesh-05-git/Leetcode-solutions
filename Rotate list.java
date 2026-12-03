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
    public ListNode rotateRight(ListNode head, int k) {
        if(k == 0 || head == null || head.next == null)  return head;
        int n = 1;
        ListNode temp = head;
        while(temp.next!=null){
            n+=1;
            temp = temp.next;
        }
        ListNode last = temp;
        k = k%n;
        if(k == 0)  return head;
        int len = n-k;
        int i = 1;
        ListNode first = head;
        while(i<len){
            first = first.next;
            i++;
        }
        ListNode newHead = first.next;
        first.next = null;
        last.next = head;
        return newHead;
    }
}
