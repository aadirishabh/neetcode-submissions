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
     public ListNode removeNthFromEnd(ListNode head, int n) {

        int length = 0;
        for(ListNode t = head;t!= null;t = t.next) length++;

        if(n > length) return head;

        int remove = length - n;

        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        
        for(int i = 0; i<remove;i++){
            prev = prev.next;
        }
        prev.next = prev.next.next;
        return dummy.next;
    }
}
