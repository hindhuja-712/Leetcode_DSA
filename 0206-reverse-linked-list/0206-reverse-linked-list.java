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
    public ListNode reverseList(ListNode head) {
        ListNode temp=head;
        ListNode temp1=head;
        ListNode temp2=head;
        int t=0;
        while(temp!=null)
        {
            t++;
            temp=temp.next;
        }
        int [] arr=new int[t];
        t=0;
        while(temp1!=null)
        {
            arr[t]=temp1.val;
            t++;
            temp1=temp1.next;
        }
        t=t-1;
        while(temp2!=null)
        {
            temp2.val=arr[t];
            temp2=temp2.next;
            t--;
        }
        return head;
    }
}