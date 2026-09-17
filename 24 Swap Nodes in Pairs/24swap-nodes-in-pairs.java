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
        
        ListNode start = dummy;

        while(true){
            if(start.next==null || start.next.next==null){
                return dummy.next;
            }
            ListNode first = start.next;
            ListNode second = start.next.next;

            start.next = second;
            first.next = second.next;
            second.next = first;

            start = first;
        }
    }
}