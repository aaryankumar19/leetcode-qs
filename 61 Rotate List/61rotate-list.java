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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null){
            return head;
        }
        if(head.next==null){
            return head;
        }

        int len=1;
        ListNode curr = head;

        while(curr.next!=null){
            curr = curr.next;
            len++;
        }

        int rot = len - (k % len);

        ListNode curr2 = head;
        while(rot>1){
            curr2 = curr2.next;
            rot--;
        }

        curr.next = head;

        ListNode res = new ListNode(0, curr2.next);
        curr2.next = null;

        return res.next;
    }
}