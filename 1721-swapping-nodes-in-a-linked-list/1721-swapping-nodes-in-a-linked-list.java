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
    public ListNode swapNodes(ListNode head, int k) {
        int t=0;
        ListNode first=head;
        while(first!=null)
        {
            t++;
            first=first.next;
        }
        ListNode san=head;
        for(int i=1;i<k;i++)
        {
            san=san.next;
        }
        int value=san.val;
        ListNode hin=head;
        for(int i=1;i<t-k+1;i++)
        {
            hin=hin.next;
        }
        int temp=san.val;
        san.val=hin.val;
        hin.val=temp;
        return head;
    }
}