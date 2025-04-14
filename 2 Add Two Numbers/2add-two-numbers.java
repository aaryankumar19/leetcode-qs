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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode a = new ListNode();
        ListNode head = a;
        int carry = 0;
        while(l1!=null || l2!=null){
            if(l1!=null && l2==null){
                a.val = l1.val+carry;
                l1=l1.next;
            }
            else if(l1==null && l2!=null){
                a.val = l2.val+carry;
                l2=l2.next;
            }
            else{
                a.val = l1.val+l2.val + carry;
                l1=l1.next;l2=l2.next;
            }
            carry = a.val>9 ? 1:0;
            a.val = a.val%10;
            if(l1==null && l2==null){
                break;  //doing thid to stop another node getting created at the end
            }
            a.next = new ListNode();
            a=a.next;
        }
        if(carry==1){
            a.next=new ListNode(1);
        }
        return head;
    }
}