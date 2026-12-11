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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null)
            return null;
        if (head.next == null)
            return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode temp = dummy;
        for (int i = 1; i < left; i++) {
            temp = temp.next;
        }
        
        ListNode tail = temp.next;
        ListNode curr = tail;
        ListNode prev =  null;

        for (int i = 0; i < right-left+1; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        
        temp.next = prev;
        tail.next = curr;

        return dummy.next;

    }
}