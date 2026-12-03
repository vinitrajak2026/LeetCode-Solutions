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
 //using 3 pointer rev linked list in group k nodes. if fewer than k nodes remain leave them unchanged
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
      ListNode temp =head;
      int count=0;
      while(count <k){
        if(temp ==null){
            return head;
        }
        temp=temp.next;
        count++;
      }  
      //reverse k nodes
      ListNode prev=null;
      ListNode curr=head;
      ListNode next= null;
      count=0;
      while(count<k){
        next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;
        count++;

      }
      head.next=reverseKGroup(curr,k);
      return prev;
    }
}