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
    public boolean isPalindrome(ListNode head) {
        ListNode mid = getmid(head);
        ListNode secondhead = reverse(mid);
        ListNode rereversehead = secondhead;
        while(head!=null && secondhead!=null){
            if(head.val!=secondhead.val) break;
            head = head.next;
            secondhead = secondhead.next;
        }
        reverse(rereversehead);
        return head==null || secondhead==null;
    }
    public ListNode getmid(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }
    public ListNode reverse(ListNode head){
        if(head==null||head.next==null) return head;
        ListNode prev = null;
        ListNode curr = head;
        ListNode nxt = curr.next;
        while(curr!=null){
            curr.next = prev;
            prev = curr;
            curr = nxt;
            if(nxt!=null) nxt = nxt.next;
        }
        return prev;
    }
}