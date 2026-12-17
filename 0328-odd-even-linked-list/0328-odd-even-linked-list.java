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
    public ListNode oddEvenList(ListNode head) {
        ListNode odd=new ListNode(0);
        ListNode temp1=odd;
        ListNode even=new ListNode(0);
        ListNode temp2=even;
        ListNode curr=head;
        int i=1;
        while(curr!=null){
            if(i%2==0){
                even.next=curr;
                even=even.next;
            }
            else{
                odd.next=curr;
                odd=odd.next;
            }
            curr=curr.next;
            i++;
        }
        even.next=null;
        odd.next=temp2.next;
        return temp1.next;
    }
}