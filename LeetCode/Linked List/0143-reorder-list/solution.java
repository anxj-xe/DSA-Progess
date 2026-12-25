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
    public void reorderList(ListNode head) {
        if(head==null || head.next == null) return;
        ListNode shead = reverse(getmid(head));
        ListNode fhead = head;
        while(shead!=null){
            ListNode temp = fhead.next;
            fhead.next = shead;
            fhead = temp;

            temp = shead.next;
            shead.next = fhead;
            shead = temp;
        }
    }
    ListNode getmid(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
        }
        ListNode last = slow;
        slow = slow.next;
        last.next = null;
        return slow;
    }
    ListNode reverse(ListNode head){
        if(head==null || head.next==null) return head;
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