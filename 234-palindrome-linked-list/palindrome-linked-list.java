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
    public ListNode mNode(ListNode head){
        ListNode s=head;
        ListNode f=head;
        while(f!=null && f.next!=null){
            s=s.next;
            f=f.next.next;
        }
        return s;
    }
    public ListNode reverse(ListNode head){
        if(head==null){
            return head;
        }
        ListNode prev = null;
        ListNode current = head;
        ListNode next = current.next;
        while(current!=null){
            current.next=prev;
            prev=current;
            current=next;
            if(next!=null){
                next=next.next;
            }
        }
        head = prev;
        return head;

    }
    public boolean isPalindrome(ListNode head) {
        ListNode mid = mNode(head);
        ListNode rev = reverse(mid);
        ListNode second = rev;
        while(head!=null && rev !=null){
            if(head.val!=rev.val){
                break;
            }
            head=head.next;
            rev=rev.next;
        }
        reverse(second);
        if(head==null || rev==null){
            return true;
        }
        else{
            return false;
        }
        
        
    }
}