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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode newlist = new ListNode();
        ListNode curr = newlist;

        while(list1!=null && list2!=null){
            if(list1.val<=list2.val){
                curr.next = list1;
                list1 = list1.next;
            }
            else{
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }

        if(list1!=null){
            curr.next = list1;
        }
        if(list2!=null){
            curr.next = list2;
        }

        return newlist.next;
    }


    // Just use old code from problem 21. Yeah, it works.
    // Took me long enough to figure out and atlast took help of gpt.
    // It was fucking easy.
    public ListNode mergeKLists(ListNode[] lists) {
        int n = lists.length;
        ListNode head = null;
        if(n==0){
            return head;
        }

        if(n==1){
            return lists[0];
        }

        head = lists[0];

        for(int i=1;i<n;i++){
            head = mergeTwoLists(head, lists[i]);
        }

        return head;
    }
}