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
        if(head==null || head.next==null) return head;
        ListNode mid = getmid(head);
        ListNode left = sortList(head);
        ListNode right = sortList(mid);
        return merge(left,right);
    }
    public ListNode getmid(ListNode head){
        ListNode prev = null;
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next!=null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = null;
        return slow;
    }
    public ListNode merge(ListNode f,ListNode s){
        ListNode ans = new ListNode(-1);
        ListNode curr = ans;
        while(f!=null && s!=null){
            if(f.val<s.val){
                curr.next = f;
                f = f.next;
            }else{
                curr.next = s;
                s = s.next;
            }
            curr = curr.next;
        }
        if(f!=null) curr.next = f;
        if(s!=null) curr.next = s;
        return ans.next;
    }
}