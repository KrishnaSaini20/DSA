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
    public ListNode deleteMiddle(ListNode head) {

        if (head == null || head.next == null) {
            return null;
        }

        int len = length(head);
        int mid = len / 2;

        ListNode prev = get(head, mid - 1);
        prev.next = prev.next.next;

        return head;
    }

    private int length(ListNode head) {
        int size = 0;
        ListNode node = head;

        while (node != null) {
            size++;
            node = node.next;
        }

        return size;
    }

    private ListNode get(ListNode head, int index) {
        ListNode node = head;

        for (int i = 0; i < index; i++) {
            node = node.next;
        }

        return node;
    }
}