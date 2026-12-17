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
        return mergeSort(head);
    }
    public ListNode mergeSort(ListNode head){
        if(head==null || head.next==null){
            return head;
        }
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode second=slow.next;
        slow.next=null;
        ListNode left=mergeSort(head);
        ListNode right=mergeSort(second);
        return mergeLists(left, right);
    }
    public ListNode mergeLists(ListNode left, ListNode right){
        ListNode dummy=new ListNode(0);
        ListNode tail=dummy;
        while(left!=null && right!=null){
            if(left.val<right.val){
                tail.next=left;
                left=left.next;
            }
            else{
                tail.next=right;
                right=right.next;
            }
            tail=tail.next;
        }
        while(left!=null){
            tail.next=left;
            left=left.next;
            tail=tail.next;
        }
        while(right!=null){
            tail.next=right;
            right=right.next;
            tail=tail.next;
        }
        return dummy.next;
    }
}