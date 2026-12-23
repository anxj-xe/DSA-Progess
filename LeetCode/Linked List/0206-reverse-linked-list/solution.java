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
    public ListNode reverseList(ListNode head) {
        // if(head==null||head.next==null) return head;
        // ListNode node = reverseList(head.next);
        // head.next.next = head;
        // head.next = null;
        // return node;
        if(head==null || head.next == null) return head;
        ListNode prev = null;
        ListNode curr = head;
        ListNode nxt = curr.next;
        while(curr!=null){
            curr.next = prev;
            prev = curr;
            curr = nxt;
            if(nxt!=null) nxt = nxt.next;
        }
        head = prev;
        return head;
    }
}