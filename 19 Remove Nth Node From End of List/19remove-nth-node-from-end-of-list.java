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
        int len=1;
        if(head==null){
            return head;
        }
        else if(head.next==null && n==1){
            head=null;
        }
        else{
            ListNode temp = head;
            while(temp.next!=null){
                temp=temp.next;
                len++;
            }
            n=len-n+1;
            System.out.println(n);
            if(n==1){
                head=head.next;
            }
            else if(n==len){
                temp=head;
                while(temp.next.next!=null){
                    temp=temp.next;
                }
                temp.next=null;
            }
            else{
                temp=head;
                while(n>2){
                    temp=temp.next;
                    n--;
                }
                temp.next = temp.next.next;
            }
            // temp=head;
            // while(n>1){
            //     temp=temp.next;
            //     n--;
            // }
        }
        return head;
    }
}