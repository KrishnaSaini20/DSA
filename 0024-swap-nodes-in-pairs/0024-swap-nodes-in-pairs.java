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
    public ListNode swapPairs(ListNode head) {
      ListNode dummy = new ListNode(0); 
      dummy.next = head; 
      ListNode prev = dummy; 
      ListNode temp = head;
       if(head == null||head.next==null){
        return head;
       }
       while(temp!=null&&temp.next!=null){
        ListNode first = temp;
        ListNode second = temp.next;
        prev.next = second;
        first.next= second.next;
        second.next = first;
        // first.next= second.next;
        prev = first;
        temp =  first.next;
        }
        return dummy.next;
    }
}