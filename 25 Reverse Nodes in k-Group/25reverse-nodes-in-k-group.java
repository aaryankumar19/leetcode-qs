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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode before = dummy;

        while(true){
            ListNode mcurr = before;

            // This will check if the division of linked list is
            // of >=k length or not. If not stop and return the answer.
            for(int i=0; i<k; i++){
                mcurr = mcurr.next;
                if(mcurr==null){
                    return dummy.next;
                }
            }

            ListNode nextGroup = mcurr.next;
            ListNode groupStart = before.next;

            // Core logik for reversal
            ListNode prev = null;
            ListNode curr = before.next;
            
            for(int i=0;i<k;i++){
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            groupStart.next = nextGroup;
            before.next = prev;

            before = groupStart;

            // Now I know why people choose farming over this
        }

    }
}