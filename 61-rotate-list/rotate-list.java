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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || k<=0 || head.next==null){
            return head;
        }
        ListNode node=head;
        int length=1;
        while(node.next!=null){
            node=node.next;
            length++;
        }
        node.next=head;

        int rot = k%length;
        int skip = length-rot;
        ListNode newHead = head;
        for(int i=0;i<skip-1;i++){
            newHead=newHead.next;
        }
        head = newHead.next;
        newHead.next = null;

        return head;
        
    }
}