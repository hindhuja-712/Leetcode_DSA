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
    public boolean isPalindrome(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null&&fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode prev=null;
        ListNode temp=slow;
        while(temp!=null)
        {
            ListNode temp1=temp.next;
            temp.next=prev;
            prev=temp;
            temp=temp1;
        }
        ListNode stemp=prev;
        while(head!=null&&stemp!=null)
        {
            if(head.val!=stemp.val)return false;
            head=head.next;
            stemp=stemp.next;
        }
        return true;
    }
}