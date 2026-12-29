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
        ListNode mid = head;
        ListNode end = head;

        while (end != null && end.next != null) {
            mid = mid.next;
            end = end.next.next;
        }
        ListNode reversedList = reverseLL(mid.next);
        mid.next = null;
        mergeLL(head, reversedList);
    }

    private ListNode reverseLL(ListNode listNode) {
        ListNode prev = null;

        while (listNode != null) {
            ListNode temp = listNode.next;
            listNode.next = prev;
            prev = listNode;
            listNode = temp;
        }
        return prev;
    }

    private void mergeLL(ListNode first, ListNode second){
        while(second!= null){
            ListNode t1 = first.next;
            ListNode t2 = second.next;
            first.next = second;
            second.next = t1;
            first = t1;
            second = t2;
        }
    }
}
