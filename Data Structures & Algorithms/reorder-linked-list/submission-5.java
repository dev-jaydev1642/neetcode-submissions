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
    public void reorderList(ListNode head) {
        if (head == null) return;

        ListNode fast = head, slow = head;

        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode secondHead = slow.next;
        slow.next = null;

        ListNode curr = secondHead, prev = null, next = null;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode secondCurr = prev;
        ListNode firstCurr = head;
        while (firstCurr != null && secondCurr != null) {
            ListNode temp = firstCurr.next;
            firstCurr.next = secondCurr;
            firstCurr = temp;

            temp = secondCurr.next;
            secondCurr.next = firstCurr;
            secondCurr = temp;
        }
    }
}
