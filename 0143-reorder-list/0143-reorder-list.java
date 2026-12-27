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
    public void reorderList(ListNode head) {
        if(head==null || head.next==null){
            return;
        }

        ListNode fast=head;
        ListNode slow=head;

        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode second=slow.next;
        slow.next=null;

        ListNode prev=null;
        ListNode curr=second;
        while(curr!=null){
            ListNode currNext=curr.next;
            curr.next=prev;
            prev=curr;
            curr=currNext;

        }

        ListNode secondHalf = prev;
        ListNode firstHalf = head;

        while(secondHalf!=null){

        ListNode nextFirst=firstHalf.next;
        ListNode nextSecond=secondHalf.next;

            firstHalf.next=secondHalf;
            secondHalf.next=nextFirst;

            firstHalf=nextFirst;
            secondHalf=nextSecond;
        }


        
    }
}