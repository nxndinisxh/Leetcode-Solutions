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
    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        while(head != null) {
            ListNode temp = head.next;
            head.next = prev;
            prev = head;
            head = temp;
        }

        return prev;
    }
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode rev = reverse(slow.next);
        slow.next = null;
        ListNode curr = head;
        
        while(rev!=null && curr!=null) {
            ListNode temp_rev = rev.next;
            ListNode temp = curr.next;
            curr.next = rev;
            rev.next = temp;
            rev = temp_rev;
            curr = temp;
        }
    }
}
