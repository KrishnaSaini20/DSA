/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        int length = 0;
        ListNode f = head;
        ListNode s = head;

        while (f != null && f.next != null) {
            f = f.next.next;
            s = s.next;
            if (f == s) {
                length = lengthCycle(s);
                break;
            }
        }

        if (length == 0) return null;

        ListNode first = head;
        ListNode second = head;
        while (length > 0) {
            second = second.next;
            length--;
        }

        while (first != second) {
            first = first.next;
            second = second.next;
        }

        return first;
    }

    private int lengthCycle(ListNode node) {
        ListNode current = node;
        int length = 0;
        do {
            current = current.next;
            length++;
        } while (current != node);
        return length;
    }
}
