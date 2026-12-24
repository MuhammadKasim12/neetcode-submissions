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

        ListNode slow=head;
        ListNode fast=head;
        
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode secondHalf =slow.next;
        slow.next=null;
        ListNode reversedList =reverseList(secondHalf);

        ListNode curr1=head;
        ListNode curr2=reversedList;

        while(curr1!=null && curr2!=null){
            ListNode temp1 =curr1.next;
            curr1.next=curr2;
            ListNode temp2 =curr2.next;
            curr2.next=temp1;
            curr1=temp1;
            curr2=temp2;
        }

        // At this point, slow is the middle node. Ready for the next step.
    }

    /*Putting your lines right into the 4-step reverse linked list flow:
    நாளையைக் காப்பது நம் கையிலே (Save Next: next = curr.next)
    இன்றை நேற்றாய்த் திருப்பி விடு (Redirect: curr.next = prev)
    நேற்று இன்றாய் மாறிடுமே (Prev gets Curr: prev = curr)
    நாளையைத் தேடி முன்னேறிடு! (Curr advances: curr = next)
     */

    private ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
