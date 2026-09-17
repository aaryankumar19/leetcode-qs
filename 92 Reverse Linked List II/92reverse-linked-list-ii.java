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
// class Solution {
//     public ListNode reverseBetween(ListNode head, int left, int right) {
//         ListNode dummy = new ListNode(0);
//         dummy.next = head;

//         ListNode currm = dummy;

//         int eles = right-left+1;

//         while(left>1){
//             currm = currm.next;
//             left--;
//         }

//         ListNode beforeLeft = currm;
//         ListNode groupStart = currm.next;

//         right = eles;
//         while(right>1){
//             currm = currm.next;
//             right--;
//         }

//         ListNode afterRight = currm.next;
//         ListNode groupLast = currm;

//         ListNode prev = beforeLeft;
//         ListNode curr = groupStart;

//         while(eles>0){
//             ListNode next = curr.next;
//             curr.next = prev;
//             prev=curr;
//             curr=next;

//             eles--;
//         }

//         beforeLeft.next = prev;
//         groupStart.next = afterRight;

//         return dummy.next;        
//     }
// }


// doing this again cuz there are cycles in the above code, gotta debug

class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode beforeLeft = dummy;

        for (int i = 1; i < left; i++) {
            beforeLeft = beforeLeft.next;
        }

        ListNode groupStart = beforeLeft.next;
        ListNode prev = null;
        ListNode curr = groupStart;

        for (int i = 0; i <= right - left; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        beforeLeft.next = prev;
        groupStart.next = curr;

        return dummy.next;
    }
}