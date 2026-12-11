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
    public ListNode middle(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public ListNode reverse(ListNode head){
        if(head==null){
            return head;
        }
        ListNode prev=null;
        ListNode current=head;
        ListNode next = current.next;
        while(current!=null){
            current.next = prev;
            prev=current;
            current = next;
            if(next!=null){
                next = next.next;
            }
        }
        head=prev;
        return prev;
    }
    public void reorderList(ListNode head) {
        if(head==null || head.next==null){
            return;
        }
        ListNode mid = middle(head);
        ListNode second = reverse(mid);
        ListNode hf=head;
        while(hf!=null && second!=null){
            ListNode temp = hf.next;
            hf.next = second;
            hf=temp;
            temp=second.next;
            second.next=hf;
            second = temp;
        }
        if(hf!=null){
            hf.next=null;
        }
    }
}
