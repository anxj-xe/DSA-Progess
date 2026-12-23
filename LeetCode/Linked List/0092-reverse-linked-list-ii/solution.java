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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head==null||head.next==null) return head;
        ListNode prev = null;
        ListNode last = null;
        ListNode curr = head;
        for(int i=1;i<left;i++){
            last = curr;
            curr = curr.next;
        }
        ListNode nxt = curr.next;
        ListNode newEnd = curr;
        ListNode tail = head;
        for(int j=1;j<right;j++) tail = tail.next;
        ListNode after = tail.next;
        while(curr!=after){
            nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
        }
        if(last!=null) last.next = prev;
        else head = prev;
        newEnd.next = after;
        return head;
    }
}