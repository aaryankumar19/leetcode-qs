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
    public ListNode middleNode(ListNode head) {
        /* ListNode tempNode = head;
        int total_len = 0;

        while(tempNode != null){
            total_len++;
            tempNode = tempNode.next;
        }
        total_len = (int)Math.floor(total_len/2);
        while(total_len>0){
            head = head.next;
            total_len--;
        }
        return head; */

        ListNode slow = head;
        ListNode fast = head;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
}