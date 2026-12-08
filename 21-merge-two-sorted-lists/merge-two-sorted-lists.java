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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode ans = new ListNode();
        ListNode ansH=ans;
        while(list1!=null && list2!=null){
            if(list1.val<=list2.val){
                ansH.next = list1;
                list1 = list1.next;
                ansH=ansH.next;
            }
            else{
                ansH.next = list2;
                list2 = list2.next;
                ansH = ansH.next;
            }
        }
        while(list1==null && list2!=null){
            ansH.next = list2;
            list2=list2.next;
            ansH=ansH.next;
        }   
        while(list1!=null && list2==null){
            ansH.next = list1;
            list1=list1.next;
            ansH=ansH.next;
        }
        return ans.next;            
    }
}