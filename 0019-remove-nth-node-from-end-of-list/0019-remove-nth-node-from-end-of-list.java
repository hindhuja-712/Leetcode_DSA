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
        int t=0;
        ListNode san=head;
        while(san!=null)
        {
            t++;
            san=san.next;
        }
        if(t==n)
        return head.next;
        san=head;
        for(int i=1;i<t-n;i++)
        {
            san=san.next;
        }
        san.next=san.next.next;
        return head;
    }
}