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
    public int pairSum(ListNode head) {
        // ListNode first=head;
        // int s=0,t=0;
        // while(first!=null)
        // {
        //     t++;
        //     first=first.next;
        // }
        // if(t<=2)
        // {
        //     while(head!=null)
        //     {
        //         s=s+head.val;
        //         head=head.next;
        //     }
        //     return s;
        // }
        ListNode fast=head;
        ListNode slow=head;
        while(fast!=null&&fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode temp=slow;
        ListNode prev=null;
        while(temp!=null)
        {
            ListNode temp1=temp.next;
            temp.next=prev;
            prev=temp;
            temp=temp1;
        }
        int max=0;
        int sum=0;
        ListNode stemp=prev;
        while(stemp!=null&&head!=null)
        {
            sum=stemp.val+head.val;
            max=Math.max(max,sum);
            stemp=stemp.next;
            head=head.next;
        }
        return max;
    }
}