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
    public ListNode deleteMiddle(ListNode head) {
        if(head==null||head.next==null)
        return null;
        ListNode curr=head;
        int t=0;
        while(curr!=null)
        {
            t++;
            curr=curr.next;
        }
        t=t/2;
        curr=head;
        for(int i=1;i<t&&curr!=null;i++)
        {
           curr=curr.next;
        }
        //if(curr!=null&&curr.next.next!=null)
        curr.next=curr.next.next;
        curr=head;
        return  curr;
    }
}