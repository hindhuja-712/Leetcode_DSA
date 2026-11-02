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
    public int getDecimalValue(ListNode head) {
        String san="";
        while(head!=null)
        {
            san=san+String.valueOf(head.val);
            head=head.next;
        }
        //IO.println(san);
        int decimal=Integer.parseInt(san,2);
        return decimal;
        
    }
}