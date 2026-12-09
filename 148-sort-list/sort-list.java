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
    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode mid = mid(head);
        ListNode right1 = mid.next;
        mid.next = null;
        ListNode first = sortList(head);
        ListNode right = sortList(right1);
        return merge(first,right);
        
    }
    ListNode merge(ListNode one, ListNode two){
        ListNode dummy = new ListNode();
        ListNode ans = dummy;
        while(one!=null && two!=null){
            if(one.val<two.val){
                ans.next = one;
                one=one.next;
                ans=ans.next;
            }
            else{
                ans.next=two;
                two=two.next;
                ans=ans.next;
            }
        }
        while(one==null&&two!=null){
            ans.next=two;
            two=two.next;
            ans=ans.next;
        }
        while(one!=null&&two==null){
            ans.next=one;
            one=one.next;
            ans=ans.next;
        }
        return dummy.next;
    }
    ListNode mid(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast=fast.next.next;
        }
        return slow;
    }

}