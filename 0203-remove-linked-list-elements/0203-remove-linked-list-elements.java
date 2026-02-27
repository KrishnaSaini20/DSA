class Solution {
    public ListNode removeElements(ListNode head, int val) {

        ListNode node = head;
        int count = 0;

        // Count occurrences
        while(node != null){
            if(node.val == val){
                count++;
            }
            node = node.next;
        }

        // Remove from head
        while(head != null && head.val == val){
            head = head.next;
            count--;
        }

        node = head;

        // Remove remaining
        while(node != null && node.next != null){
            if(node.next.val == val){
                node.next = node.next.next;
                count--;
            } else {
                node = node.next;
            }
        }

        return head;
    }
}