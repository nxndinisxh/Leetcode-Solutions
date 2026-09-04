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
    public ListNode func(ListNode head, ListNode prev) {
        if(head == null) return prev;

        ListNode temp= func(head.next, head);
        head.next = prev;
        return temp;
    }
    public ListNode reverseList(ListNode head) {
        return func(head, null);
    }
}
